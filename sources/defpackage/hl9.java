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
public final class hl9 extends scc {
    public static final ArrayList A4 = new ArrayList();
    public boolean A3;
    public float B3;
    public float C3;
    public float D3;
    public float E3;
    public View F3;
    public p82 G3;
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
    public uj9 R3;
    public int S3;
    public vi9 T3;
    public final r82 U3;
    public ArrayList V3;
    public int W3;
    public int X3;
    public int Y3;
    public boolean Z3;
    public ml0 a4;
    public boolean b4;
    public final zk9 c4;
    public final fk9 d4;
    public final al9 e4;
    public final bl9 f4;
    public final cl9 g4;
    public final IdentityHashMap h4;
    public final IdentityHashMap i4;
    public ml0 j4;
    public ml0 k4;
    public final dl9 l4;
    public final nk9 m4;
    public final int n3;
    public final ok9 n4;
    public final wqb o3;
    public final pk9 o4;
    public final fl9 p3;
    public final qk9 p4;
    public s67 q3;
    public po9 q4;
    public boolean r3;
    public bw5 r4;
    public TL_iv.RichMessage s3;
    public int s4;
    public final ArrayList t3;
    public int t4;
    public final HashMap u3;
    public final gk9 u4;
    public final vk9 v3;
    public final rk9 v4;
    public final npb w3;
    public final e29 w4;
    public int x3;
    public final ArrayList x4;
    public int y3;
    public td9 y4;
    public int z3;
    public int z4;

    public hl9(Context context, int i, wqb wqbVar, fl9 fl9Var) {
        super(context, i, 0, false, new tl8(r1, (byte) 12), new y89(r1, (byte) 6), null, wqbVar);
        this.r3 = true;
        this.t3 = new ArrayList();
        this.u3 = new HashMap();
        this.x3 = -1;
        this.y3 = -1;
        this.z3 = 0;
        this.U3 = new r82(this, (byte) 3);
        this.Z3 = true;
        this.c4 = new zk9(this);
        this.d4 = new fk9(this);
        this.e4 = new al9(this);
        this.f4 = new bl9(this);
        this.g4 = new cl9(this);
        this.h4 = new IdentityHashMap();
        this.i4 = new IdentityHashMap();
        this.l4 = new dl9(this);
        this.m4 = new nk9(this);
        this.n4 = new ok9(this);
        this.o4 = new pk9(this);
        this.p4 = new qk9(this);
        this.s4 = -1;
        this.t4 = -1;
        this.u4 = new gk9(this);
        this.v4 = new rk9(this);
        e29 e29Var = new e29(this, (byte) 5);
        this.w4 = e29Var;
        this.x4 = new ArrayList();
        this.z4 = -1;
        hl9[] hl9VarArr = {this};
        this.n3 = i;
        this.o3 = wqbVar;
        this.p3 = fl9Var;
        this.g3.r = false;
        setClipToPadding(false);
        setClipChildren(false);
        G1(new tl8(this, (byte) 13), false);
        setReorderLongPressEnabled(false);
        B1(true);
        vk9 vk9Var = new vk9(this, fl9Var);
        this.v3 = vk9Var;
        vk9Var.Q(this);
        vk9Var.z0 = this.f3;
        npb m = vk9Var.m(context);
        this.w3 = m;
        hm.B2(m);
        vk9Var.D = new xk9(this, fl9Var);
        j(new ck1(this, fl9Var, (byte) 11));
        this.R3 = new uj9(e29Var);
    }

    public static boolean A3(TL_iv.PageBlock pageBlock) {
        if (!(pageBlock instanceof TL_iv.pageBlockHeading1) && !(pageBlock instanceof TL_iv.pageBlockHeading2) && !(pageBlock instanceof TL_iv.pageBlockHeading3) && !(pageBlock instanceof TL_iv.pageBlockHeading4) && !(pageBlock instanceof TL_iv.pageBlockHeading5) && !(pageBlock instanceof TL_iv.pageBlockHeading6)) {
            return false;
        }
        return true;
    }

    public static boolean B3(TL_iv.PageBlock pageBlock) {
        if (!(pageBlock instanceof TL_iv.pageBlockPhoto) && !(pageBlock instanceof TL_iv.pageBlockVideo) && !z3(pageBlock)) {
            return false;
        }
        return true;
    }

    public static boolean C3(TL_iv.PageBlock pageBlock) {
        if (!(pageBlock instanceof TL_iv.pageBlockDivider) && !(pageBlock instanceof TL_iv.pageBlockPhoto) && !(pageBlock instanceof TL_iv.pageBlockVideo) && !(pageBlock instanceof TL_iv.pageBlockCollage) && !(pageBlock instanceof TL_iv.pageBlockSlideshow) && !(pageBlock instanceof TL_iv.pageBlockAudio) && !(pageBlock instanceof TL_iv.pageBlockDocument) && !(pageBlock instanceof TL_iv.pageBlockMath) && !(pageBlock instanceof TL_iv.pageBlockMap) && !(pageBlock instanceof TL_iv.pageBlockTable) && !(pageBlock instanceof TL_iv.pageBlockButtonRow) && !(pageBlock instanceof TL_iv.pageBlockList) && !(pageBlock instanceof TL_iv.pageBlockOrderedList)) {
            return false;
        }
        return true;
    }

    public static boolean D3(ml0 ml0Var) {
        if (ml0Var != null && !ml0Var.i && !v3(ml0Var) && (ml0Var.b instanceof TL_iv.pageBlockParagraph) && ml0Var.c == 0 && ml0Var.d == 0 && !ml0Var.e && ml0Var.k.isEmpty()) {
            return true;
        }
        return false;
    }

    public static void H2(ml0 ml0Var, ArrayList arrayList) {
        int i;
        int i2;
        TLRPC.Document document;
        TL_iv.pageBlockCollage pageblockcollage;
        long j;
        TL_iv.PageBlock pageBlock = ml0Var.b;
        if (pageBlock instanceof TL_iv.pageBlockDivider) {
            arrayList.add(pageBlock);
        } else if (pageBlock instanceof TL_iv.pageBlockPhoto) {
            n27 n27Var = ml0Var.g;
            if (n27Var != null && n27Var.b()) {
                TL_iv.PageBlock pageBlock2 = ml0Var.b;
                if (((TL_iv.pageBlockPhoto) pageBlock2).photo_id != 0) {
                    if (pageBlock2.caption == null) {
                        pageBlock2.caption = new TL_iv.PageCaption();
                        ml0Var.b.caption.text = new TL_iv.textEmpty();
                        ml0Var.b.caption.credit = new TL_iv.textEmpty();
                    }
                    arrayList.add(ml0Var.b);
                }
            }
        } else if (pageBlock instanceof TL_iv.pageBlockVideo) {
            n27 n27Var2 = ml0Var.g;
            if (n27Var2 != null && n27Var2.b()) {
                TL_iv.PageBlock pageBlock3 = ml0Var.b;
                if (((TL_iv.pageBlockVideo) pageBlock3).video_id != 0) {
                    if (pageBlock3.caption == null) {
                        pageBlock3.caption = new TL_iv.PageCaption();
                        ml0Var.b.caption.text = new TL_iv.textEmpty();
                        ml0Var.b.caption.credit = new TL_iv.textEmpty();
                    }
                    arrayList.add(ml0Var.b);
                }
            }
        } else {
            boolean z3 = z3(pageBlock);
            TL_iv.PageBlock pageBlock4 = ml0Var.b;
            if (z3) {
                ArrayList e3 = e3(pageBlock4);
                List P3 = P3(ml0Var);
                ArrayList<TL_iv.PageBlock> arrayList2 = new ArrayList<>();
                for (int i3 = 0; e3 != null && i3 < e3.size() && i3 < P3.size(); i3++) {
                    TL_iv.PageBlock pageBlock5 = (TL_iv.PageBlock) e3.get(i3);
                    if (((n27) P3.get(i3)).b()) {
                        if (pageBlock5 instanceof TL_iv.pageBlockPhoto) {
                            j = ((TL_iv.pageBlockPhoto) pageBlock5).photo_id;
                        } else if (pageBlock5 instanceof TL_iv.pageBlockVideo) {
                            j = ((TL_iv.pageBlockVideo) pageBlock5).video_id;
                        } else {
                            j = 0;
                        }
                        if (j != 0) {
                            ai9.d(pageBlock5);
                            arrayList2.add(pageBlock5);
                        }
                    }
                }
                if (arrayList2.size() >= 2) {
                    if (ml0Var.b instanceof TL_iv.pageBlockSlideshow) {
                        TL_iv.pageBlockSlideshow pageblockslideshow = new TL_iv.pageBlockSlideshow();
                        pageblockslideshow.items = arrayList2;
                        pageblockslideshow.caption = ml0Var.b.caption;
                        pageblockcollage = pageblockslideshow;
                    } else {
                        TL_iv.pageBlockCollage pageblockcollage2 = new TL_iv.pageBlockCollage();
                        pageblockcollage2.items = arrayList2;
                        pageblockcollage2.caption = ml0Var.b.caption;
                        pageblockcollage = pageblockcollage2;
                    }
                    ai9.d(pageblockcollage);
                    arrayList.add(pageblockcollage);
                } else if (arrayList2.size() == 1) {
                    arrayList.add(arrayList2.get(0));
                }
            } else if (pageBlock4 instanceof TL_iv.pageBlockAudio) {
                n27 n27Var3 = ml0Var.g;
                if (n27Var3 != null && n27Var3.b()) {
                    TL_iv.PageBlock pageBlock6 = ml0Var.b;
                    if (((TL_iv.pageBlockAudio) pageBlock6).audio_id != 0) {
                        if (pageBlock6.caption == null) {
                            pageBlock6.caption = new TL_iv.PageCaption();
                            ml0Var.b.caption.text = new TL_iv.textEmpty();
                            ml0Var.b.caption.credit = new TL_iv.textEmpty();
                        }
                        arrayList.add(ml0Var.b);
                    }
                }
            } else if (pageBlock4 instanceof TL_iv.pageBlockDocument) {
                n27 n27Var4 = ml0Var.g;
                if (n27Var4 != null && (document = n27Var4.h) != null) {
                    ((TL_iv.pageBlockDocument) pageBlock4).document_id = document.id;
                }
                if (n27Var4 != null && n27Var4.b()) {
                    TL_iv.PageBlock pageBlock7 = ml0Var.b;
                    if (((TL_iv.pageBlockDocument) pageBlock7).document_id != 0) {
                        ai9.d(pageBlock7);
                        arrayList.add(ml0Var.b);
                    }
                }
            } else if (pageBlock4 instanceof TL_iv.pageBlockMap) {
                TL_iv.pageBlockMap pageblockmap = (TL_iv.pageBlockMap) pageBlock4;
                int i4 = yl9.N;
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
                    arrayList.add(ml0Var.b);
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
                                    amb.c(pagetablecell, "");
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
                if (T4(pageblocktable)) {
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

    public static boolean I2(TL_iv.PageBlock pageBlock) {
        if (!(pageBlock instanceof TL_iv.pageBlockPreformatted) && !(pageBlock instanceof TL_iv.pageBlockBlockquote) && !(pageBlock instanceof TL_iv.pageBlockPullquote)) {
            return false;
        }
        return true;
    }

    public static void J2(TL_iv.PageBlock pageBlock) {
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

    public static void L2(ArrayList arrayList, ArrayList arrayList2, int i, boolean z, int i2, boolean z2, boolean z3) {
        boolean z4 = false;
        if (arrayList2 != null) {
            for (int i3 = 0; i3 < arrayList2.size(); i3++) {
                TL_iv.PageBlock pageBlock = (TL_iv.PageBlock) arrayList2.get(i3);
                if (!(pageBlock instanceof TL_iv.pageBlockList) && !(pageBlock instanceof TL_iv.pageBlockOrderedList)) {
                    if (!z4) {
                        if (pageBlock instanceof TL_iv.pageBlockParagraph) {
                            Q1(arrayList, ((TL_iv.pageBlockParagraph) pageBlock).text, i, i2, z2, z3);
                        } else {
                            ml0 ml0Var = new ml0(pageBlock, i, i2);
                            ml0Var.e = z2;
                            ml0Var.f = z3;
                            arrayList.add(ml0Var);
                        }
                        z4 = true;
                    } else {
                        arrayList.add(new ml0(pageBlock, i, z ? 1 : 0));
                    }
                } else {
                    if (!z4) {
                        Q1(arrayList, null, i, i2, z2, z3);
                        z4 = true;
                    }
                    M2(arrayList, pageBlock, i + 1);
                }
            }
        }
        if (!z4) {
            Q1(arrayList, null, i, i2, z2, z3);
        }
    }

    public static TL_iv.PageBlock L3(ml0 ml0Var, n27 n27Var) {
        int i;
        boolean z3 = z3(ml0Var.b);
        TL_iv.PageBlock pageBlock = ml0Var.b;
        if (z3) {
            ArrayList e3 = e3(pageBlock);
            ArrayList arrayList = ml0Var.h;
            if (arrayList != null) {
                i = arrayList.indexOf(n27Var);
            } else {
                i = -1;
            }
            if (i >= 0 && e3 != null && i < e3.size()) {
                return (TL_iv.PageBlock) e3.get(i);
            }
            return null;
        }
        return pageBlock;
    }

    public static void M2(ArrayList arrayList, TL_iv.PageBlock pageBlock, int i) {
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
                    Q1(arrayList, ((TL_iv.TL_pageListOrderedItemText) pageListOrderedItem2).text, i, i3, pageListOrderedItem2.checkbox, pageListOrderedItem2.checked);
                } else if (pageListOrderedItem2 instanceof TL_iv.TL_pageListOrderedItemBlocks) {
                    int i4 = i3;
                    L2(arrayList, ((TL_iv.TL_pageListOrderedItemBlocks) pageListOrderedItem2).blocks, i, true, i4, pageListOrderedItem2.checkbox, pageListOrderedItem2.checked);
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
                Q1(arrayList, ((TL_iv.TL_pageListItemText) pageListItem2).text, i, 0, pageListItem2.checkbox, pageListItem2.checked);
            } else if (pageListItem2 instanceof TL_iv.TL_pageListItemBlocks) {
                L2(arrayList, ((TL_iv.TL_pageListItemBlocks) pageListItem2).blocks, i, false, 0, pageListItem2.checkbox, pageListItem2.checked);
            }
        }
    }

    public static void M3(defpackage.hl9[] r20, java.util.ArrayList r21, defpackage.ncc r22) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.hl9.M3(hl9[], java.util.ArrayList, ncc):void");
    }

    public static List P3(ml0 ml0Var) {
        if (ml0Var == null) {
            return Collections.EMPTY_LIST;
        }
        if (z3(ml0Var.b)) {
            ArrayList arrayList = ml0Var.h;
            if (arrayList != null) {
                return arrayList;
            }
            return Collections.EMPTY_LIST;
        }
        n27 n27Var = ml0Var.g;
        if (n27Var != null) {
            return Collections.singletonList(n27Var);
        }
        return Collections.EMPTY_LIST;
    }

    public static void Q1(ArrayList arrayList, TL_iv.RichText richText, int i, int i2, boolean z, boolean z2) {
        TL_iv.pageBlockParagraph pageblockparagraph = new TL_iv.pageBlockParagraph();
        if (richText == null) {
            richText = new TL_iv.textEmpty();
        }
        pageblockparagraph.text = richText;
        ml0 ml0Var = new ml0(pageblockparagraph, i, i2);
        ml0Var.e = z;
        ml0Var.f = z2;
        arrayList.add(ml0Var);
    }

    public static vi9 Q3(View view) {
        if (view instanceof cp9) {
            return ((cp9) view).getEditText();
        }
        if (view instanceof bi9) {
            return ((bi9) view).getCaptionEditText();
        }
        if (view instanceof ji9) {
            return ((ji9) view).getEditText();
        }
        return null;
    }

    public static TL_iv.PageBlock R3(TL_iv.PageBlock pageBlock) {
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

    public static po9 S2(vi9 vi9Var) {
        for (ViewParent parent = vi9Var.getParent(); parent != null; parent = parent.getParent()) {
            if (parent instanceof po9) {
                return (po9) parent;
            }
        }
        return null;
    }

    public static n27 S3(lq6 lq6Var, String str) {
        boolean z;
        int i;
        n27 n27Var = new n27();
        n27Var.b = lq6Var.b;
        n27Var.e = str;
        n27Var.j = lq6Var.F;
        n27Var.k = lq6Var.G;
        String str2 = lq6Var.h;
        int i2 = 0;
        if (str2 != null && str != null && str.equals(str2)) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            i = 0;
        } else {
            i = lq6Var.J;
        }
        n27Var.l = i;
        if (!z) {
            i2 = lq6Var.K;
        }
        n27Var.m = i2;
        n27Var.a = (byte) 1;
        n27Var.f = 0.0f;
        return n27Var;
    }

    public static boolean T4(TL_iv.pageBlockTable pageblocktable) {
        TL_iv.RichText richText = pageblocktable.title;
        if (richText != null && !TextUtils.isEmpty(ep9.l(richText))) {
            return true;
        }
        if (pageblocktable.rows == null) {
            return false;
        }
        for (int i = 0; i < pageblocktable.rows.size(); i++) {
            TL_iv.pageTableRow pagetablerow = pageblocktable.rows.get(i);
            for (int i2 = 0; i2 < pagetablerow.cells.size(); i2++) {
                if (!amb.g(pagetablerow.cells.get(i2)).isEmpty()) {
                    return true;
                }
            }
        }
        return false;
    }

    public static void U2(ArrayList arrayList, ArrayList arrayList2, Map map) {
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
                        arrayList.add(new ml0(pageblockdetails, 0, 0));
                        int size2 = arrayList.size();
                        U2(arrayList, pageblockdetails.blocks, map);
                        if (arrayList.size() == size2) {
                            arrayList.add(new ml0(new TL_iv.pageBlockParagraph(), 0, 0));
                        }
                        ml0 ml0Var = new ml0(new TL_iv.pageBlockParagraph(), 0, 0);
                        ml0Var.i = true;
                        arrayList.add(ml0Var);
                    } else if (pageBlock instanceof TL_iv.pageBlockBlockquoteBlocks) {
                        TL_iv.pageBlockBlockquoteBlocks pageblockblockquoteblocks = (TL_iv.pageBlockBlockquoteBlocks) pageBlock;
                        long a = ei9.a();
                        U2(arrayList, pageblockblockquoteblocks.blocks, map);
                        for (int size3 = arrayList.size(); size3 < arrayList.size(); size3++) {
                            ((ml0) arrayList.get(size3)).k.add(0, Long.valueOf(a));
                        }
                        if (map != null && (richText = pageblockblockquoteblocks.caption) != null && !(richText instanceof TL_iv.textEmpty)) {
                            map.put(Long.valueOf(a), pageblockblockquoteblocks.caption);
                        }
                    } else {
                        arrayList.add(new ml0(pageBlock, 0, 0));
                    }
                } else {
                    M2(arrayList, pageBlock, 1);
                }
            }
        }
    }

    public static FrameLayout U4(po9 po9Var, boolean z) {
        int i;
        so9 m;
        amb model = po9Var.getModel();
        if (model != null) {
            int i2 = Integer.MAX_VALUE;
            if (z) {
                i = -1;
            } else {
                i = Integer.MAX_VALUE;
            }
            TL_iv.pageTableCell pagetablecell = null;
            for (TL_iv.pageTableCell pagetablecell2 : po9Var.getSelectedCells()) {
                int a = model.a(pagetablecell2);
                int o = z ? (amb.o(pagetablecell2) + model.b(pagetablecell2)) - 1 : model.b(pagetablecell2);
                if (!z ? o < i || (o == i && a < i2) : o > i || (o == i && a < i2)) {
                    pagetablecell = pagetablecell2;
                    i2 = a;
                    i = o;
                }
            }
            if (pagetablecell != null && (m = po9Var.getGrid().m(pagetablecell)) != null) {
                return m;
            }
        }
        return po9Var;
    }

    public static ArrayList V2(TL_iv.RichMessage richMessage, HashMap hashMap) {
        ArrayList arrayList = new ArrayList();
        U2(arrayList, richMessage.blocks, hashMap);
        return arrayList;
    }

    public static ArrayList e3(TL_iv.PageBlock pageBlock) {
        if (pageBlock instanceof TL_iv.pageBlockCollage) {
            return ((TL_iv.pageBlockCollage) pageBlock).items;
        }
        if (pageBlock instanceof TL_iv.pageBlockSlideshow) {
            return ((TL_iv.pageBlockSlideshow) pageBlock).items;
        }
        return null;
    }

    public static int[] g5(po9 po9Var) {
        int i;
        int i2;
        amb ambVar = po9Var.G;
        if (ambVar != null) {
            i = ambVar.g.size();
        } else {
            i = 0;
        }
        while (i >= 0) {
            vi9 n = po9Var.n(i);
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

    public static boolean j3(TL_iv.PageBlock pageBlock) {
        if (!(pageBlock instanceof TL_iv.pageBlockMap) && !(pageBlock instanceof TL_iv.pageBlockAudio) && !(pageBlock instanceof TL_iv.pageBlockDocument) && !B3(pageBlock)) {
            return false;
        }
        return true;
    }

    public static boolean j4(vi9 vi9Var, float f, float f2) {
        int[] iArr;
        if (vi9Var != null && vi9Var.getVisibility() == 0) {
            vi9Var.getLocationOnScreen(new int[2]);
            float f3 = f - iArr[0];
            float f4 = f2 - iArr[1];
            if (f3 >= 0.0f && f4 >= 0.0f && f3 <= vi9Var.getWidth() && f4 <= vi9Var.getHeight()) {
                int offsetForPosition = vi9Var.getOffsetForPosition(f3, f4);
                if (offsetForPosition < 0) {
                    offsetForPosition = 0;
                }
                vi9Var.P();
                vi9Var.setSelection(Math.max(0, Math.min(offsetForPosition, vi9Var.length())));
                return true;
            }
        }
        return false;
    }

    public static int n4(int i, ml0 ml0Var, boolean z) {
        int i2;
        if (ml0Var == null) {
            return hm.L(2.0f);
        }
        if (z) {
            i2 = ml0Var.l;
        } else {
            i2 = ml0Var.m;
        }
        int size = ml0Var.k.size() - i2;
        return mk9.y(16.0f, Math.max(0, i - size), hm.L(2.0f));
    }

    public static int o4(ml0 ml0Var, ml0 ml0Var2) {
        ArrayList arrayList = ml0Var.k;
        int i = 0;
        if (ml0Var2 == null) {
            return 0;
        }
        ArrayList arrayList2 = ml0Var2.k;
        int min = Math.min(arrayList.size(), arrayList2.size());
        while (i < min && ((Long) arrayList.get(i)).equals(arrayList2.get(i))) {
            i++;
        }
        return i;
    }

    public void setEditTextsLocked(boolean z) {
        for (int i = 0; i < getChildCount(); i++) {
            View childAt = getChildAt(i);
            if (childAt instanceof cp9) {
                ((cp9) childAt).setLocked(z);
            } else if (childAt instanceof po9) {
                ((po9) childAt).setLocked(z);
            } else if (childAt instanceof bi9) {
                ((bi9) childAt).getCaptionEditText().setLocked(z);
            } else if (childAt instanceof ji9) {
                ((ji9) childAt).setLocked(z);
            } else if (childAt instanceof ni9) {
                childAt.invalidate();
            }
        }
    }

    public static boolean t3(int i) {
        if (i != 21 && i != 22 && i != 19 && i != 20) {
            return false;
        }
        return true;
    }

    public static int u2(int i) {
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

    public static boolean v3(ml0 ml0Var) {
        if (ml0Var != null && (ml0Var.b instanceof TL_iv.pageBlockDetails)) {
            return true;
        }
        return false;
    }

    public static boolean x3(TL_iv.PageBlock pageBlock) {
        if ((pageBlock instanceof TL_iv.pageBlockBlockquote) || (pageBlock instanceof TL_iv.pageBlockBlockquoteBlocks) || (pageBlock instanceof TL_iv.pageBlockPullquote) || C3(pageBlock) || (pageBlock instanceof TL_iv.pageBlockDetails) || !cp9.y(pageBlock).isEmpty()) {
            return false;
        }
        return true;
    }

    public static boolean y3(TL_iv.PageBlock pageBlock) {
        if (!C3(pageBlock) && !(pageBlock instanceof TL_iv.pageBlockDetails)) {
            return true;
        }
        return false;
    }

    public static boolean z3(TL_iv.PageBlock pageBlock) {
        if (!(pageBlock instanceof TL_iv.pageBlockCollage) && !(pageBlock instanceof TL_iv.pageBlockSlideshow)) {
            return false;
        }
        return true;
    }

    public final void A2() {
        uj9 uj9Var = this.R3;
        if (uj9Var != null) {
            uj9Var.h();
        }
        ArrayList arrayList = this.t3;
        SpannableStringBuilder g = mm9.g(arrayList);
        E2();
        arrayList.clear();
        HashMap hashMap = this.u3;
        hashMap.clear();
        this.s3 = null;
        U2(arrayList, mm9.b(g), hashMap);
        this.g3.O(false);
        uj9 uj9Var2 = this.R3;
        if (uj9Var2 != null) {
            uj9Var2.h();
        }
        fl9 fl9Var = this.p3;
        if (fl9Var != null) {
            fl9Var.onContentChanged();
            fl9Var.N();
        }
    }

    public final void A4(int i, int i2, int i3) {
        vi9 editText;
        if (i >= 0) {
            View m = this.f3.m(i);
            if (m instanceof cp9) {
                cp9 cp9Var = (cp9) m;
                if (i2 == 1 && cp9Var.l()) {
                    editText = cp9Var.getAuthorEditText();
                } else {
                    editText = cp9Var.getEditText();
                }
                editText.P();
                editText.setSelection(Math.max(0, Math.min(i3, editText.length())));
            } else if (m instanceof po9) {
                po9 po9Var = (po9) m;
                vi9 n = po9Var.n(i2);
                if (n == null) {
                    n = po9Var.n(0);
                }
                if (n != null) {
                    n.P();
                    n.setSelection(Math.max(0, Math.min(i3, n.length())));
                }
            } else if (m instanceof bi9) {
                vi9 captionEditText = ((bi9) m).getCaptionEditText();
                captionEditText.P();
                captionEditText.setSelection(Math.max(0, Math.min(i3, captionEditText.length())));
            }
        }
    }

    public final ml0 B2() {
        int i;
        ml0 C4;
        ml0 O2 = O2();
        if (O2 != null) {
            return O2;
        }
        vk9 vk9Var = this.v3;
        if (vk9Var != null && (i = vk9Var.p0) >= 0 && (C4 = C4(i)) != null) {
            return C4;
        }
        return null;
    }

    public final void B4() {
        for (int i = 0; i < getChildCount(); i++) {
            View childAt = getChildAt(i);
            if (childAt instanceof rh9) {
                rh9 rh9Var = (rh9) childAt;
                rh9Var.b.a(rh9Var.a, new y89(rh9Var, (byte) 3));
            }
        }
        invalidate();
    }

    public final void C2() {
        ArrayList arrayList;
        vk9 vk9Var = this.v3;
        int i = vk9Var.p0;
        int i2 = vk9Var.r0;
        int i3 = vk9Var.s0;
        if (!U1(i, i2, i3, vk9Var.u0, new String[]{""})) {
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
                ml0 ml0Var = (ml0) arrayList3.get(max);
                if (ml0Var.t == 0 && arrayList.indexOf(ml0Var) >= 0) {
                    arrayList2.add(ml0Var);
                }
                max++;
            }
            if (!arrayList2.isEmpty()) {
                uj9 uj9Var = this.R3;
                if (uj9Var != null) {
                    uj9Var.d();
                }
                int indexOf = arrayList.indexOf(arrayList2.get(0));
                arrayList.removeAll(arrayList2);
                if (arrayList.isEmpty()) {
                    arrayList.add(new ml0(new TL_iv.pageBlockParagraph(), 0, 0));
                }
                HashMap hashMap = this.u3;
                if (!hashMap.isEmpty()) {
                    HashSet hashSet = new HashSet();
                    for (int i4 = 0; i4 < arrayList.size(); i4++) {
                        hashSet.addAll(((ml0) arrayList.get(i4)).k);
                    }
                    hashMap.keySet().retainAll(hashSet);
                }
                v2();
                U3();
                v4();
                vk9Var.e(false);
                this.g3.O(false);
                uj9 uj9Var2 = this.R3;
                if (uj9Var2 != null) {
                    uj9Var2.h();
                }
                post(new bk9(this, (ml0) arrayList.get(Math.max(0, Math.min(indexOf, arrayList.size() - 1))), (byte) 0));
            }
        }
    }

    public final ml0 C4(int i) {
        if (i >= 0) {
            ArrayList arrayList = this.x4;
            if (i < arrayList.size()) {
                return (ml0) arrayList.get(i);
            }
            return null;
        }
        return null;
    }

    public final boolean D2() {
        vk9 vk9Var = this.v3;
        if (vk9Var != null && vk9Var.w()) {
            vk9Var.e(false);
            return true;
        } else if (this.q4 == null) {
            return false;
        } else {
            K2();
            return true;
        }
    }

    public final void D4() {
        ArrayList arrayList = this.t3;
        arrayList.clear();
        arrayList.add(new ml0(new TL_iv.pageBlockHeading1(), 0, 0));
        arrayList.add(new ml0(new TL_iv.pageBlockParagraph(), 0, 0));
        this.g3.O(false);
    }

    public final void E2() {
        vk9 vk9Var = this.v3;
        if (vk9Var != null) {
            vk9Var.e(true);
        }
        K2();
        l3();
        IdentityHashMap identityHashMap = this.h4;
        for (km9 km9Var : identityHashMap.values()) {
            km9Var.b();
        }
        identityHashMap.clear();
        IdentityHashMap identityHashMap2 = this.i4;
        for (gm9 gm9Var : identityHashMap2.values()) {
            gm9Var.a();
        }
        identityHashMap2.clear();
    }

    public final boolean E3() {
        int i;
        ml0 C4;
        vk9 vk9Var = this.v3;
        if (vk9Var != null && vk9Var.w() && (i = vk9Var.p0) == vk9Var.s0 && i >= 0 && i < this.x4.size() && vk9Var.q0 == 1 && vk9Var.t0 == 1 && (C4 = C4(i)) != null && cp9.n(C4.b)) {
            return true;
        }
        return false;
    }

    public final View E4(int i) {
        if (i < 0) {
            return null;
        }
        return this.f3.m(i);
    }

    @Override
    public final boolean F1() {
        return this.b4;
    }

    public final int F2(int i) {
        int i2 = 0;
        for (int i3 = 0; i3 < i; i3++) {
            ArrayList arrayList = this.t3;
            if (i3 >= arrayList.size()) {
                break;
            }
            if (v3((ml0) arrayList.get(i3))) {
                i2++;
            } else if (((ml0) arrayList.get(i3)).i) {
                i2--;
            }
        }
        return i2;
    }

    public final boolean F3(int i, int i2) {
        if (i >= 0) {
            ArrayList arrayList = this.t3;
            if (i2 < arrayList.size() && i <= i2) {
                boolean z = false;
                while (i <= i2) {
                    ml0 ml0Var = (ml0) arrayList.get(i);
                    if (!ml0Var.i && !v3(ml0Var)) {
                        if (!ml0Var.k.isEmpty() || cp9.n(ml0Var.b)) {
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

    public final int[] F4() {
        int i;
        ArrayList arrayList = this.t3;
        vk9 vk9Var = this.v3;
        if (vk9Var != null && vk9Var.w()) {
            int indexOf = arrayList.indexOf(C4(vk9Var.p0));
            int indexOf2 = arrayList.indexOf(C4(vk9Var.s0));
            if (indexOf >= 0 && indexOf2 >= 0) {
                return new int[]{Math.min(indexOf, indexOf2), Math.max(indexOf, indexOf2)};
            }
            return null;
        }
        ml0 O2 = O2();
        if (O2 != null) {
            i = arrayList.indexOf(O2);
        } else {
            i = -1;
        }
        if (i >= 0) {
            return new int[]{i, i};
        }
        return null;
    }

    public final vi9 G2(int i) {
        if (!v3(C4(i))) {
            return null;
        }
        View E4 = E4(i);
        if (!(E4 instanceof ji9)) {
            return null;
        }
        return ((ji9) E4).getEditText();
    }

    public final boolean G3() {
        vk9 vk9Var = this.v3;
        if (vk9Var != null && vk9Var.w()) {
            int i = vk9Var.p0;
            int i2 = vk9Var.s0;
            if (i >= 0 && i2 >= 0 && i2 >= i) {
                boolean z = false;
                while (i <= i2) {
                    ml0 C4 = C4(i);
                    if (C4 != null) {
                        if (A3(C4.b)) {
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

    public final boolean G4() {
        int i;
        int i2;
        int i3;
        int i4;
        vk9 vk9Var = this.v3;
        if (vk9Var != null && vk9Var.w()) {
            if (J3()) {
                int i5 = vk9Var.p0;
                int i6 = vk9Var.q0;
                int i7 = vk9Var.t0;
                int i8 = vk9Var.r0;
                int i9 = vk9Var.u0;
                for (int i10 = i6; i10 <= i7; i10++) {
                    vi9 S4 = S4(i5, i10);
                    if (S4 != null) {
                        int length = S4.length();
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
            } else if (w3()) {
                vi9 G2 = G2(vk9Var.p0);
                if (G2 != null && Math.max(0, Math.min(Math.min(vk9Var.r0, vk9Var.u0), G2.length())) < Math.max(0, Math.min(Math.max(vk9Var.r0, vk9Var.u0), G2.length()))) {
                    return true;
                }
            } else if (u3()) {
                vi9 q2 = q2(vk9Var.p0);
                if (q2 != null) {
                    int i11 = vk9Var.r0;
                    int i12 = vk9Var.u0;
                    if (Math.max(0, Math.min(Math.min(i11, i12), q2.length())) < Math.max(0, Math.min(Math.max(i11, i12), q2.length()))) {
                        return true;
                    }
                }
            } else {
                boolean E3 = E3();
                int i13 = vk9Var.p0;
                if (E3) {
                    vi9 m4 = m4(i13);
                    if (m4 != null) {
                        int i14 = vk9Var.r0;
                        int i15 = vk9Var.u0;
                        if (Math.max(0, Math.min(Math.min(i14, i15), m4.length())) < Math.max(0, Math.min(Math.max(i14, i15), m4.length()))) {
                            return true;
                        }
                    }
                } else {
                    int i16 = vk9Var.s0;
                    int i17 = vk9Var.r0;
                    int i18 = vk9Var.u0;
                    if (i13 >= 0 && i16 >= 0 && i16 >= i13 && i16 < this.x4.size()) {
                        for (int i19 = i13; i19 <= i16; i19++) {
                            ml0 C4 = C4(i19);
                            if (C4 != null) {
                                if (C4.t == 0) {
                                    TL_iv.PageBlock pageBlock = C4.b;
                                    if (!y3(pageBlock)) {
                                        continue;
                                    } else if (pageBlock instanceof TL_iv.pageBlockPreformatted) {
                                        continue;
                                    }
                                }
                                int f2 = f2(i19);
                                if (i19 == i13) {
                                    i = i17;
                                } else {
                                    i = 0;
                                }
                                if (i19 == i16) {
                                    i2 = i18;
                                } else {
                                    i2 = f2;
                                }
                                if (Math.max(0, Math.min(i, f2)) < Math.max(0, Math.min(i2, f2))) {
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
    public final void H1() {
        fl9 fl9Var = this.p3;
        if (fl9Var != null) {
            fl9Var.u();
        }
    }

    public final boolean H3(int r8, int r9, int r10, int r11, int r12) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.hl9.H3(int, int, int, int, int):boolean");
    }

    public final int[] H4() {
        vk9 vk9Var = this.v3;
        if (vk9Var != null) {
            int i = vk9Var.p0;
            int i2 = vk9Var.s0;
            if (i >= 0 && i2 >= 0) {
                ml0 C4 = C4(i);
                ml0 C42 = C4(i2);
                if (C4 != null && C42 != null) {
                    ArrayList arrayList = this.t3;
                    int indexOf = arrayList.indexOf(C4);
                    int indexOf2 = arrayList.indexOf(C42);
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
    public final void I1() {
        fl9 fl9Var = this.p3;
        if (fl9Var != null) {
            fl9Var.J();
        }
        B4();
    }

    public final boolean I3(int i, int i2, int i3, int i4, int i5, int i6) {
        int i7;
        int i8;
        boolean z = false;
        for (int i9 = i3; i9 <= i5; i9++) {
            vi9 S4 = S4(i2, i9);
            if (S4 != null) {
                int length = S4.length();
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
                } else if ((S4.c(max, max2) & i) == 0) {
                    return false;
                } else {
                    z = true;
                }
            }
        }
        return z;
    }

    public final void I4(vi9 vi9Var) {
        vi9Var.d2 = this.r3;
        vi9Var.D(new p82(this, (byte) 4));
    }

    @Override
    public final void J1(xa9 xa9Var) {
        fl9 fl9Var = this.p3;
        if (fl9Var != null && xa9Var != null) {
            View view = xa9Var.a;
            int[] iArr = new int[2];
            view.getLocationOnScreen(iArr);
            view.getWidth();
            this.b4 = fl9Var.a(view.getHeight() + iArr[1]);
        }
    }

    public final boolean J3() {
        vk9 vk9Var = this.v3;
        if (vk9Var != null && vk9Var.w()) {
            int i = vk9Var.p0;
            int i2 = vk9Var.s0;
            ml0 C4 = C4(i);
            if (i == i2 && C4 != null && (C4.b instanceof TL_iv.pageBlockTable)) {
                return true;
            }
            return false;
        }
        return false;
    }

    public final void J4(defpackage.po9 r37) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.hl9.J4(po9):void");
    }

    @Override
    public final void K1(xa9 xa9Var) {
        ml0 ml0Var = this.a4;
        this.a4 = null;
        this.b4 = false;
        if (ml0Var != null) {
            uj9 uj9Var = this.R3;
            if (uj9Var != null) {
                uj9Var.d();
            }
            u4(ml0Var);
            uj9 uj9Var2 = this.R3;
            if (uj9Var2 != null) {
                uj9Var2.h();
            }
            fl9 fl9Var = this.p3;
            if (fl9Var != null) {
                fl9Var.onContentChanged();
            }
        } else if (xa9Var != null) {
            View view = xa9Var.a;
            view.setTranslationX(0.0f);
            view.setTranslationY(0.0f);
        }
    }

    public final void K2() {
        if (this.J3) {
            requestDisallowInterceptTouchEvent(false);
        }
        this.J3 = false;
        this.K3 = false;
        this.L3 = null;
        this.M3 = null;
        bw5 bw5Var = this.r4;
        if (bw5Var != null) {
            this.r4 = null;
            bw5Var.u();
        }
        po9 po9Var = this.q4;
        if (po9Var != null) {
            LinkedHashSet linkedHashSet = po9Var.I;
            if (!linkedHashSet.isEmpty()) {
                linkedHashSet.clear();
                po9Var.w.invalidate();
                po9Var.v();
            }
            this.q4 = null;
        }
        this.t4 = -1;
        this.s4 = -1;
        setEditTextsLocked(false);
    }

    public final boolean K3() {
        gs gsVar = ye7.t1(this.n3).m4;
        int i = 0;
        int i2 = 0;
        while (true) {
            ArrayList arrayList = this.t3;
            if (i >= arrayList.size()) {
                break;
            }
            i2 += P3((ml0) arrayList.get(i)).size();
            i++;
        }
        ArrayList X2 = X2();
        ?? obj = new Object();
        obj.d = i2;
        obj.b = X2.size() + obj.b;
        for (int i3 = 0; i3 < X2.size(); i3++) {
            vj9.b((TL_iv.PageBlock) X2.get(i3), 1, obj);
        }
        if (obj.a > gsVar.g0.f() || obj.b > gsVar.h0.f() || obj.c > gsVar.i0.f() || obj.d > gsVar.j0.f() || obj.e > gsVar.k0.f()) {
            return false;
        }
        return true;
    }

    public final cp9 K4() {
        vk9 vk9Var = this.v3;
        if (vk9Var != null && vk9Var.w()) {
            int i = vk9Var.p0;
            int i2 = vk9Var.s0;
            ml0 C4 = C4(i);
            if (i == i2 && C4 != null && y3(C4.b)) {
                return s2(i);
            }
            return null;
        }
        return null;
    }

    @Override
    public final void L1(xa9 xa9Var) {
        int b;
        ebc G;
        ml0 ml0Var = null;
        if (xa9Var != null && (b = xa9Var.b()) >= 0 && (G = this.g3.G(b)) != null) {
            Object obj = G.H;
            if (obj instanceof ml0) {
                ml0Var = (ml0) obj;
            }
        }
        this.a4 = ml0Var;
        this.b4 = false;
        fl9 fl9Var = this.p3;
        if (fl9Var != null) {
            fl9Var.i();
        }
    }

    public final Editable L4(int i, int i2, int i3, int i4) {
        if (i == i3) {
            if (v3(C4(i))) {
                vi9 G2 = G2(i);
                if (G2 != null) {
                    return G2.getText();
                }
                return null;
            } else if (E3()) {
                vi9 m4 = m4(i);
                if (m4 != null) {
                    return m4.getText();
                }
                return null;
            } else {
                ml0 C4 = C4(i);
                if (C4 != null && y3(C4.b)) {
                    int f2 = f2(i);
                    if (mk9.g(i2, i4, f2, 0) < ow6.A(i2, i4, f2, 0)) {
                        cp9 s2 = s2(i);
                        if (s2 != null) {
                            return s2.getEditText().getText();
                        }
                        return cp9.z(C4.b);
                    }
                    return null;
                }
                return null;
            }
        }
        return null;
    }

    public final org.telegram.tgnet.tl.TL_iv.PageBlock M4(defpackage.ml0 r3, int r4, int r5) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.hl9.M4(ml0, int, int):org.telegram.tgnet.tl.TL_iv$PageBlock");
    }

    public final vi9 N2() {
        View findFocus = findFocus();
        if (findFocus instanceof vi9) {
            return (vi9) findFocus;
        }
        for (int i = 0; i < getChildCount(); i++) {
            View childAt = getChildAt(i);
            if (childAt instanceof cp9) {
                return ((cp9) childAt).getEditText();
            }
        }
        return null;
    }

    public final int[] N3(int i) {
        int i2 = 0;
        int i3 = 0;
        while (true) {
            int size = this.V3.size();
            ArrayList arrayList = this.V3;
            if (i2 < size) {
                int length = cp9.y(((ml0) arrayList.get(i2)).b).length();
                if (i <= i3 + length) {
                    return new int[]{i2, i - i3};
                }
                i3 += length + 1;
                i2++;
            } else {
                int size2 = arrayList.size() - 1;
                return new int[]{size2, cp9.y(((ml0) this.V3.get(size2)).b).length()};
            }
        }
    }

    public final boolean N4(int r10, int r11, int r12, int r13, java.util.ArrayList r14) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.hl9.N4(int, int, int, int, java.util.ArrayList):boolean");
    }

    public final boolean O1(ml0 ml0Var, ml0 ml0Var2, int i) {
        float f;
        if (y3(ml0Var.b)) {
            TL_iv.PageBlock pageBlock = ml0Var2.b;
            ArrayList arrayList = ml0Var2.k;
            if (y3(pageBlock)) {
                View E1 = E1(ml0Var2);
                if (E1 instanceof cp9) {
                    vi9 editText = ((cp9) E1).getEditText();
                    if (editText.isFocused()) {
                        SpannableStringBuilder z = cp9.z(ml0Var.b);
                        Paint.FontMetricsInt fontMetricsInt = editText.getPaint().getFontMetricsInt();
                        if (A3(ml0Var.b)) {
                            f = 0.85f;
                        } else {
                            f = 1.0f;
                        }
                        CharSequence n = uw3.n(z, fontMetricsInt, false, null, 0, f, 0);
                        int length = n.length();
                        Editable text = editText.getText();
                        if (text != null && n.length() != 0) {
                            editText.j2 = true;
                            text.insert(0, n);
                            editText.j2 = false;
                        }
                        cp9.b(ml0Var.b, editText.getText());
                        ml0Var2.b = ml0Var.b;
                        ml0Var2.c = ml0Var.c;
                        ml0Var2.d = ml0Var.d;
                        ml0Var2.e = ml0Var.e;
                        ml0Var2.f = ml0Var.f;
                        arrayList.clear();
                        arrayList.addAll(ml0Var.k);
                        this.t3.remove(i - 1);
                        v2();
                        v4();
                        e5();
                        editText.setSelection(Math.min(length, editText.length()));
                        return true;
                    }
                }
            }
        }
        return false;
    }

    public final ml0 O2() {
        for (int i = 0; i < getChildCount(); i++) {
            View childAt = getChildAt(i);
            if (childAt instanceof cp9) {
                cp9 cp9Var = (cp9) childAt;
                if (cp9Var.getEditText().isFocused() || (cp9Var.l() && cp9Var.h.isFocused())) {
                    return cp9Var.getRow();
                }
            }
        }
        return null;
    }

    public final int O3(int i) {
        int i2 = 1;
        int i3 = i + 1;
        while (true) {
            ArrayList arrayList = this.t3;
            if (i3 < arrayList.size()) {
                ml0 ml0Var = (ml0) arrayList.get(i3);
                if (v3(ml0Var)) {
                    i2++;
                } else if (ml0Var.i && i2 - 1 == 0) {
                    return i3;
                }
                i3++;
            } else {
                return arrayList.size();
            }
        }
    }

    public final void O4(View view) {
        xa9 U;
        int b;
        if (view != null && this.h3 != null && this.k3 && (U = U(view)) != null && (b = U.b()) >= 0 && this.g3.H(b) >= 0) {
            this.I3 = true;
            vk9 vk9Var = this.v3;
            if (vk9Var.w()) {
                vk9Var.e(false);
            }
            try {
                view.performHapticFeedback(0);
            } catch (Exception unused) {
            }
            this.h3.s(U);
        }
    }

    public final void P1(org.telegram.tgnet.tl.TL_iv.PageBlock r9) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.hl9.P1(org.telegram.tgnet.tl.TL_iv$PageBlock):void");
    }

    public final po9 P2() {
        View findFocus = findFocus();
        if (findFocus instanceof vi9) {
            return S2((vi9) findFocus);
        }
        return null;
    }

    public final void P4(ml0 ml0Var, n27 n27Var, lq6 lq6Var) {
        float f;
        km9 km9Var = (km9) this.h4.remove(n27Var);
        if (km9Var != null) {
            km9Var.b();
        }
        IdentityHashMap identityHashMap = this.i4;
        gm9 gm9Var = (gm9) identityHashMap.remove(n27Var);
        if (gm9Var != null) {
            gm9Var.a();
        }
        n27Var.a = (byte) 1;
        n27Var.f = 0.0f;
        gm9 gm9Var2 = new gm9(this.n3, lq6Var, new wn3((ViewGroup) this, (Object) n27Var, (Object) ml0Var, (byte) 29));
        identityHashMap.put(n27Var, gm9Var2);
        if (!gm9Var2.f && !gm9Var2.h && !gm9Var2.n) {
            gm9Var2.f = true;
            int i = lq6Var.F;
            int i2 = lq6Var.G;
            if (i <= 0 || i2 <= 0) {
                try {
                    BitmapFactory.Options options = new BitmapFactory.Options();
                    options.inJustDecodeBounds = true;
                    BitmapFactory.decodeFile(lq6Var.I, options);
                    i = options.outWidth;
                    i2 = options.outHeight;
                } catch (Exception unused) {
                }
            }
            qhc qhcVar = null;
            r8 = null;
            ArrayList arrayList = null;
            qhcVar = null;
            if (i > 0 && i2 > 0) {
                int i3 = lq6Var.J;
                if (i3 == 90 || i3 == 270) {
                    int i4 = i2;
                    i2 = i;
                    i = i4;
                }
                qhc qhcVar2 = new qhc();
                qhcVar2.a = 0L;
                qhcVar2.d = 0.0f;
                long j = 3000;
                qhcVar2.b = Math.min(3000L, lq6Var.t);
                while (true) {
                    long j2 = qhcVar2.b;
                    if (j2 > 0) {
                        if (j2 < 1000) {
                            qhcVar2.b = j2 << 1;
                        } else {
                            j = j2;
                            break;
                        }
                    } else {
                        qhcVar2.b = 3000L;
                        break;
                    }
                }
                qhcVar2.e = (float) j;
                qhcVar2.f = 1;
                qhcVar2.g = 0;
                qhcVar2.o = lq6Var.I;
                qhcVar2.q = (int) ((f / 1000.0f) * 115200.0f);
                qhcVar2.r = j;
                qhcVar2.n = 30;
                qhcVar2.v = j;
                qhcVar2.A = lq6Var.o;
                String str = lq6Var.k;
                if (str != null) {
                    qhcVar2.B = str;
                    ArrayList arrayList2 = lq6Var.q;
                    if (arrayList2 != null && !arrayList2.isEmpty()) {
                        arrayList = lq6Var.q;
                    }
                    qhcVar2.G = arrayList;
                } else {
                    qhcVar2.B = lq6Var.j;
                    qhcVar2.G = lq6Var.p;
                }
                qhcVar2.I = true;
                dq6 dq6Var = lq6Var.A;
                if (dq6Var != null) {
                    int i5 = dq6Var.k;
                    if (i5 == 90 || i5 == 270) {
                        int i6 = i2;
                        i2 = i;
                        i = i6;
                    }
                    i = (int) (i * dq6Var.e);
                    i2 = (int) (i2 * dq6Var.f);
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
                qhcVar2.k = i7;
                qhcVar2.h = i7;
                qhcVar2.l = i8;
                qhcVar2.i = i8;
                qhcVar2.m = -1;
                qhcVar2.t = true;
                qhcVar2.c = 0L;
                qhcVar = qhcVar2;
            }
            gm9Var2.d = qhcVar;
            if (qhcVar != null && qhcVar.b()) {
                TLRPC.TL_message tL_message = new TLRPC.TL_message();
                tL_message.id = 1;
                String absolutePath = new File(ad4.z(4), "rich_anim_" + rha.p() + ".mp4").getAbsolutePath();
                gm9Var2.e = absolutePath;
                tL_message.attachPath = absolutePath;
                s67 s67Var = new s67(gm9Var2.a, tL_message, null, false, false);
                gm9Var2.c = s67Var;
                s67Var.r0 = gm9Var2.d;
                op7 f4 = op7.f(gm9Var2.a);
                f4.a(gm9Var2, op7.a2);
                f4.a(gm9Var2, op7.b2);
                f4.a(gm9Var2, op7.c2);
                MediaController.z().j0(gm9Var2.c, false, false, false);
                return;
            }
            gm9Var2.b();
        }
    }

    public final TLRPC.Document Q2(long j) {
        ArrayList<TLRPC.Document> arrayList;
        TLRPC.Document document;
        int i = (j > 0L ? 1 : (j == 0L ? 0 : -1));
        TLRPC.Document document2 = null;
        if (i == 0) {
            return null;
        }
        int i2 = 0;
        for (int i3 = 0; i3 < this.t3.size(); i3++) {
            for (n27 n27Var : P3((ml0) this.t3.get(i3))) {
                if (n27Var != null && (document = n27Var.h) != null && document.id == j) {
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
        HashMap hashMap = fm9.a;
        synchronized (fm9.class) {
            if (i != 0) {
                document2 = (TLRPC.Document) fm9.b.get(Long.valueOf(j));
            }
        }
        return document2;
    }

    public final void Q4(ml0 ml0Var, n27 n27Var, String str, boolean z, int i, int i2, int i3) {
        IdentityHashMap identityHashMap = this.h4;
        km9 km9Var = (km9) identityHashMap.remove(n27Var);
        if (km9Var != null) {
            km9Var.b();
        }
        km9 km9Var2 = new km9(this.n3, str, z, i, i2, i3, new uk9(this, n27Var, ml0Var));
        identityHashMap.put(n27Var, km9Var2);
        km9Var2.d();
    }

    public final void R1(ml0 ml0Var, lq6 lq6Var) {
        TL_iv.PageBlock pageblockvideo;
        hl9 hl9Var;
        if (ml0Var != null && B3(ml0Var.b)) {
            String str = lq6Var.h;
            if (str == null) {
                str = lq6Var.I;
            }
            String str2 = str;
            if (!TextUtils.isEmpty(str2)) {
                uj9 uj9Var = this.R3;
                if (uj9Var != null) {
                    uj9Var.d();
                }
                n27 S3 = S3(lq6Var, str2);
                boolean c = gm9.c(lq6Var);
                if (!lq6Var.b && !c) {
                    pageblockvideo = new TL_iv.pageBlockPhoto();
                } else {
                    pageblockvideo = new TL_iv.pageBlockVideo();
                }
                if (z3(ml0Var.b)) {
                    e3(ml0Var.b).add(pageblockvideo);
                    ArrayList arrayList = ml0Var.h;
                    if (arrayList == null) {
                        arrayList = new ArrayList();
                        ml0Var.h = arrayList;
                    }
                    arrayList.add(S3);
                } else {
                    n27 n27Var = ml0Var.g;
                    if (n27Var != null && n27Var.a != 0) {
                        TL_iv.pageBlockCollage pageblockcollage = new TL_iv.pageBlockCollage();
                        pageblockcollage.caption = ml0Var.b.caption;
                        ai9.d(pageblockcollage);
                        ArrayList<TL_iv.PageBlock> arrayList2 = new ArrayList<>();
                        pageblockcollage.items = arrayList2;
                        arrayList2.add(ml0Var.b);
                        pageblockcollage.items.add(pageblockvideo);
                        ArrayList arrayList3 = new ArrayList();
                        ml0Var.h = arrayList3;
                        arrayList3.add(ml0Var.g);
                        ml0Var.h.add(S3);
                        ml0Var.g = null;
                        ml0Var.b = pageblockcollage;
                    } else {
                        ml0Var.b = pageblockvideo;
                        ml0Var.g = S3;
                    }
                }
                this.g3.O(false);
                q4(ml0Var);
                if (c) {
                    P4(ml0Var, S3, lq6Var);
                    hl9Var = this;
                } else {
                    hl9Var = this;
                    hl9Var.Q4(ml0Var, S3, str2, lq6Var.b, lq6Var.F, lq6Var.G, lq6Var.E);
                }
                uj9 uj9Var2 = hl9Var.R3;
                if (uj9Var2 != null) {
                    uj9Var2.h();
                }
                hl9Var.p3.onContentChanged();
            }
        }
    }

    public final int R2(int i, int i2) {
        while (i >= 0) {
            ArrayList arrayList = this.t3;
            if (i >= arrayList.size()) {
                break;
            }
            ml0 ml0Var = (ml0) arrayList.get(i);
            if (!ml0Var.i) {
                int i3 = -1;
                int i4 = 0;
                for (int i5 = 0; i5 < i; i5++) {
                    ml0 ml0Var2 = (ml0) arrayList.get(i5);
                    if (v3(ml0Var2)) {
                        i4++;
                        if (i3 == -1 && !((TL_iv.pageBlockDetails) ml0Var2.b).open) {
                            i3 = i4;
                        }
                    } else if (ml0Var2.i) {
                        if (i3 != -1 && i4 == i3) {
                            i3 = -1;
                        }
                        i4--;
                    }
                }
                if (i3 == -1) {
                    TL_iv.PageBlock pageBlock = ml0Var.b;
                    if (!C3(pageBlock) || j3(pageBlock) || (pageBlock instanceof TL_iv.pageBlockTable)) {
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

    public final Editable R4(ml0 ml0Var) {
        View E1 = E1(ml0Var);
        if (E1 instanceof cp9) {
            return ((cp9) E1).getEditText().getText();
        }
        return cp9.z(ml0Var.b);
    }

    public final void S1(TL_iv.RichMessage richMessage) {
        ArrayList<TL_iv.PageBlock> arrayList;
        int indexOf;
        if (richMessage != null && (arrayList = richMessage.blocks) != null && !arrayList.isEmpty()) {
            uj9 uj9Var = this.R3;
            if (uj9Var != null) {
                uj9Var.d();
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
            U2(arrayList4, richMessage.blocks, this.u3);
            if (!arrayList4.isEmpty()) {
                for (int i = 0; i < arrayList4.size(); i++) {
                    y4((ml0) arrayList4.get(i));
                }
                ArrayList arrayList5 = this.t3;
                int size = arrayList5.size();
                ml0 O2 = O2();
                if (O2 != null && (indexOf = arrayList5.indexOf(O2)) >= 0) {
                    TL_iv.PageBlock pageBlock = O2.b;
                    if ((pageBlock instanceof TL_iv.pageBlockParagraph) && cp9.y(pageBlock).isEmpty()) {
                        arrayList5.remove(indexOf);
                        size = indexOf;
                    } else {
                        size = indexOf + 1;
                    }
                }
                arrayList5.addAll(size, arrayList4);
                U3();
                v4();
                this.g3.O(false);
                uj9 uj9Var2 = this.R3;
                if (uj9Var2 != null) {
                    uj9Var2.h();
                }
                fl9 fl9Var = this.p3;
                if (fl9Var != null) {
                    fl9Var.onContentChanged();
                }
            }
        }
    }

    public final vi9 S4(int i, int i2) {
        View E4 = E4(i);
        if (!(E4 instanceof po9)) {
            return null;
        }
        return ((po9) E4).n(i2);
    }

    public final ml0 T1(ml0 ml0Var, int i) {
        int i2;
        ArrayList arrayList = this.x4;
        int indexOf = arrayList.indexOf(ml0Var);
        if (indexOf >= 0 && (i2 = indexOf + i) >= 0 && i2 < arrayList.size()) {
            ml0 ml0Var2 = (ml0) arrayList.get(i2);
            if (ml0Var2.t != 0) {
                return ml0Var2;
            }
            return null;
        }
        return null;
    }

    public final void T2() {
        for (int i = 0; i < getChildCount(); i++) {
            View childAt = getChildAt(i);
            if (childAt instanceof cp9) {
                cp9 cp9Var = (cp9) childAt;
                cp9Var.f.K();
                cp9Var.h.K();
            } else if (childAt instanceof bi9) {
                ((bi9) childAt).getCaptionEditText().K();
            } else if (childAt instanceof ji9) {
                ((ji9) childAt).getEditText().K();
            }
        }
    }

    public final ml0 T3(int i, int i2) {
        while (i >= 0) {
            ArrayList arrayList = this.x4;
            if (i < arrayList.size()) {
                ml0 ml0Var = (ml0) arrayList.get(i);
                if (!ml0Var.i) {
                    if (ml0Var.t == 0) {
                        TL_iv.PageBlock pageBlock = ml0Var.b;
                        if (C3(pageBlock) && !j3(pageBlock) && !(pageBlock instanceof TL_iv.pageBlockTable)) {
                        }
                    }
                    return ml0Var;
                }
                i += i2;
            } else {
                return null;
            }
        }
        return null;
    }

    public final boolean U1(int r22, int r23, int r24, int r25, java.lang.String[] r26) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.hl9.U1(int, int, int, int, java.lang.String[]):boolean");
    }

    public final void U3() {
        int i = 0;
        while (true) {
            ArrayList arrayList = this.t3;
            if (i < arrayList.size()) {
                ml0 ml0Var = (ml0) arrayList.get(i);
                if (!ml0Var.k.isEmpty() && cp9.n(ml0Var.b)) {
                    long a = ei9.a();
                    TL_iv.RichText h = cp9.h(ml0Var.b);
                    if (h != null && !(h instanceof TL_iv.textEmpty)) {
                        this.u3.put(Long.valueOf(a), h);
                    }
                    ml0Var.k.add(Long.valueOf(a));
                    TL_iv.pageBlockParagraph pageblockparagraph = new TL_iv.pageBlockParagraph();
                    pageblockparagraph.text = ml0Var.b.text;
                    ml0Var.b = pageblockparagraph;
                }
                i++;
            } else {
                return;
            }
        }
    }

    public final void V1() {
        cp9 cp9Var;
        ml0 ml0Var;
        zo9 zo9Var;
        this.g3.T();
        for (int i = 0; i < getChildCount(); i++) {
            View childAt = getChildAt(i);
            if ((childAt instanceof cp9) && (ml0Var = (cp9Var = (cp9) childAt).y) != null && (zo9Var = cp9Var.E) != null) {
                cp9Var.d(ml0Var, zo9Var, cp9Var.F);
            }
        }
    }

    public final void V3(ml0 ml0Var) {
        ArrayList arrayList = this.t3;
        int indexOf = arrayList.indexOf(ml0Var);
        if (indexOf < 0) {
            return;
        }
        uj9 uj9Var = this.R3;
        if (uj9Var != null) {
            uj9Var.d();
        }
        ml0 ml0Var2 = new ml0(new TL_iv.pageBlockParagraph(), 0, 0);
        ml0Var2.k.addAll(ml0Var.k);
        arrayList.add(indexOf + 1, ml0Var2);
        v4();
        this.g3.O(false);
        uj9 uj9Var2 = this.R3;
        if (uj9Var2 != null) {
            uj9Var2.h();
        }
        post(new bk9(this, ml0Var2, (byte) 24));
    }

    public final void V4() {
        boolean z;
        int[] F4 = F4();
        if (F4 != null) {
            int i = F4[0];
            int i2 = F4[1];
            if (i >= 0) {
                ArrayList arrayList = this.t3;
                if (i2 < arrayList.size() && i <= i2) {
                    uj9 uj9Var = this.R3;
                    if (uj9Var != null) {
                        uj9Var.d();
                    }
                    if (F3(i, i2)) {
                        for (int i3 = i; i3 <= i2; i3++) {
                            ml0 ml0Var = (ml0) arrayList.get(i3);
                            boolean z2 = ml0Var.i;
                            ArrayList arrayList2 = ml0Var.k;
                            if (!z2 && !v3(ml0Var)) {
                                if (cp9.n(ml0Var.b)) {
                                    TL_iv.pageBlockParagraph pageblockparagraph = new TL_iv.pageBlockParagraph();
                                    pageblockparagraph.text = ml0Var.b.text;
                                    ml0Var.b = pageblockparagraph;
                                } else if (!arrayList2.isEmpty()) {
                                    te4.v(1, arrayList2);
                                }
                            }
                        }
                    } else {
                        long a = ei9.a();
                        for (int i4 = i; i4 <= i2; i4++) {
                            ml0 ml0Var2 = (ml0) arrayList.get(i4);
                            boolean z3 = ml0Var2.i;
                            ArrayList arrayList3 = ml0Var2.k;
                            if (!z3 && !v3(ml0Var2)) {
                                if (cp9.n(ml0Var2.b)) {
                                    long a2 = ei9.a();
                                    TL_iv.RichText h = cp9.h(ml0Var2.b);
                                    if (h != null && !(h instanceof TL_iv.textEmpty)) {
                                        this.u3.put(Long.valueOf(a2), h);
                                    }
                                    arrayList3.add(Long.valueOf(a2));
                                    TL_iv.pageBlockParagraph pageblockparagraph2 = new TL_iv.pageBlockParagraph();
                                    pageblockparagraph2.text = ml0Var2.b.text;
                                    ml0Var2.b = pageblockparagraph2;
                                }
                                arrayList3.add(0, Long.valueOf(a));
                            }
                        }
                    }
                    v2();
                    U3();
                    v4();
                    vk9 vk9Var = this.v3;
                    if (vk9Var != null && vk9Var.w()) {
                        z = true;
                    } else {
                        z = false;
                    }
                    ml0 ml0Var3 = (ml0) arrayList.get(Math.max(0, Math.min(i, arrayList.size() - 1)));
                    ml0 ml0Var4 = (ml0) arrayList.get(Math.max(0, Math.min(i2, arrayList.size() - 1)));
                    this.g3.O(false);
                    uj9 uj9Var2 = this.R3;
                    if (uj9Var2 != null) {
                        uj9Var2.h();
                    }
                    if (z) {
                        post(new bd8(this, ml0Var3, ml0Var4, (byte) 21));
                    } else {
                        post(new bk9(this, ml0Var3, (byte) 16));
                    }
                }
            }
        }
    }

    public final boolean W1(int i, int i2) {
        vk9 vk9Var;
        ArrayList arrayList = this.V3;
        if (arrayList != null && !arrayList.isEmpty()) {
            int max = Math.max(0, Math.min(i, i2));
            int max2 = Math.max(0, Math.max(i, i2));
            int[] N3 = N3(max);
            int[] N32 = N3(max2);
            ml0 ml0Var = (ml0) this.V3.get(N3[0]);
            if (N3[0] != N32[0] && max != max2) {
                View E1 = E1(ml0Var);
                View E12 = E1(this.V3.get(N32[0]));
                if ((E1 instanceof cp9) && (E12 instanceof cp9)) {
                    int i3 = 0;
                    while (true) {
                        ArrayList arrayList2 = this.t3;
                        int size = arrayList2.size();
                        vk9Var = this.v3;
                        if (i3 >= size) {
                            break;
                        }
                        vk9Var.W(i3, cp9.y(((ml0) arrayList2.get(i3)).b));
                        i3++;
                    }
                    cp9 cp9Var = (cp9) E1;
                    int length = cp9Var.getEditText().length();
                    if (N3[1] >= length) {
                        length = Math.max(0, length - 1);
                    }
                    if (!vk9Var.i0(cp9Var, 0, N3[1], length)) {
                        cp9Var.A();
                        return true;
                    }
                    vk9Var.a0(0, N32[1], (cp9) E12);
                    return true;
                }
            } else {
                View E13 = E1(ml0Var);
                if (E13 instanceof cp9) {
                    cp9 cp9Var2 = (cp9) E13;
                    cp9Var2.A();
                    vi9 editText = cp9Var2.getEditText();
                    int length2 = editText.length();
                    editText.setSelection(Math.min(N3[1], length2), Math.min(N32[1], length2));
                }
            }
            return false;
        }
        return true;
    }

    public final ArrayList W2(int i, int i2, int i3, boolean z) {
        TL_iv.pageBlockBlockquoteBlocks pageblockblockquoteblocks;
        TL_iv.RichText textempty;
        boolean z2;
        hl9 hl9Var;
        int i4;
        int i5;
        hl9 hl9Var2;
        ArrayList arrayList = new ArrayList();
        int i6 = i;
        while (i6 < i2) {
            ArrayList arrayList2 = this.t3;
            ml0 ml0Var = (ml0) arrayList2.get(i6);
            boolean z3 = ml0Var.i;
            ArrayList arrayList3 = ml0Var.k;
            if (z3) {
                i6++;
            } else if (arrayList3.size() > i3) {
                Long l = (Long) arrayList3.get(i3);
                long longValue = l.longValue();
                int i7 = i6 + 1;
                while (i7 < i2) {
                    ml0 ml0Var2 = (ml0) arrayList2.get(i7);
                    if (ml0Var2.k.size() <= i3 || ((Long) ml0Var2.k.get(i3)).longValue() != longValue) {
                        break;
                    }
                    i7++;
                }
                ArrayList<TL_iv.PageBlock> W2 = this.W2(i6, i7, i3 + 1, true);
                if (W2.isEmpty()) {
                    pageblockblockquoteblocks = null;
                } else {
                    TL_iv.RichText richText = (TL_iv.RichText) this.u3.get(l);
                    if (richText == null) {
                        richText = new TL_iv.textEmpty();
                    }
                    if (W2.size() == 1 && (W2.get(0) instanceof TL_iv.pageBlockParagraph)) {
                        TL_iv.pageBlockBlockquote pageblockblockquote = new TL_iv.pageBlockBlockquote();
                        if (W2.get(0).text != null) {
                            textempty = W2.get(0).text;
                        } else {
                            textempty = new TL_iv.textEmpty();
                        }
                        pageblockblockquote.text = textempty;
                        pageblockblockquote.caption = richText;
                        pageblockblockquoteblocks = pageblockblockquote;
                    } else {
                        pageblockblockquoteblocks = new TL_iv.pageBlockBlockquoteBlocks();
                        pageblockblockquoteblocks.blocks = W2;
                        pageblockblockquoteblocks.caption = richText;
                    }
                }
                if (pageblockblockquoteblocks != null) {
                    arrayList.add(pageblockblockquoteblocks);
                }
                i6 = i7;
            } else if (v3(ml0Var)) {
                TL_iv.pageBlockDetails pageblockdetails = (TL_iv.pageBlockDetails) ml0Var.b;
                if (pageblockdetails.title == null) {
                    pageblockdetails.title = new TL_iv.textEmpty();
                }
                int O3 = this.O3(i6);
                pageblockdetails.blocks = this.W2(i6 + 1, Math.min(O3, i2), i3, true);
                arrayList.add(pageblockdetails);
                i6 = O3 + 1;
            } else {
                int i8 = ml0Var.c;
                if (i8 <= 0) {
                    H2(ml0Var, arrayList);
                    i6++;
                    i4 = i2;
                    i5 = i3;
                    hl9Var2 = this;
                } else {
                    int[] iArr = {i6};
                    if (ml0Var.d > 0) {
                        z2 = true;
                        i4 = i2;
                        i5 = i3;
                        hl9Var = this;
                    } else {
                        z2 = false;
                        hl9Var = this;
                        i4 = i2;
                        i5 = i3;
                    }
                    TL_iv.PageBlock h2 = hl9Var.h2(i6, i8, i4, i5, z2, iArr);
                    hl9Var2 = hl9Var;
                    if (h2 != null) {
                        arrayList.add(h2);
                    }
                    int i9 = iArr[0];
                    if (i9 <= 0) {
                        i6 = i4;
                    } else {
                        i6 = i9;
                    }
                }
                this = hl9Var2;
                i2 = i4;
                i3 = i5;
            }
        }
        if (!z) {
            while (!arrayList.isEmpty() && x3((TL_iv.PageBlock) arrayList.get(0))) {
                arrayList.remove(0);
            }
            while (!arrayList.isEmpty() && x3((TL_iv.PageBlock) b10.g(1, arrayList))) {
                te4.v(1, arrayList);
            }
        }
        return arrayList;
    }

    public final boolean W3(defpackage.ml0 r18, boolean r19) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.hl9.W3(ml0, boolean):boolean");
    }

    public final void W4(defpackage.ml0 r4, org.telegram.tgnet.tl.TL_iv.PageBlock r5, int r6, int r7, boolean r8, boolean r9) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.hl9.W4(ml0, org.telegram.tgnet.tl.TL_iv$PageBlock, int, int, boolean, boolean):void");
    }

    public final void X1() {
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
                ml0 ml0Var = (ml0) arrayList6.get(i8);
                ArrayList arrayList7 = ml0Var.j;
                ArrayList arrayList8 = ml0Var.k;
                arrayList7.clear();
                int i9 = 1;
                if (ml0Var.i) {
                    if (!arrayList.isEmpty()) {
                        te4.v(1, arrayList);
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
                        arrayList7.add((ei9) arrayList.get(i11));
                    }
                    int max = Math.max(i7, ml0Var.c);
                    if (max == 0) {
                        arrayList2.clear();
                        arrayList3.clear();
                        arrayList4.clear();
                        arrayList5.clear();
                    } else {
                        if (ml0Var.d > 0) {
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
                                arrayList2.add(Long.valueOf(ei9.a()));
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
                                if (((Long) arrayList5.get(i13)).longValue() != 0 && C3(ml0Var.b)) {
                                    ((Integer) arrayList4.get(i13)).getClass();
                                    ((Long) arrayList5.get(i13)).getClass();
                                } else {
                                    arrayList4.set(i13, Integer.valueOf(((Integer) arrayList4.get(i13)).intValue() + 1));
                                    arrayList5.set(i13, Long.valueOf(ml0Var.a));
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
                    if (v3(ml0Var)) {
                        boolean z2 = ((TL_iv.pageBlockDetails) ml0Var.b).open;
                        ei9.a();
                        arrayList.add(new Object());
                        arrayList2.clear();
                        arrayList3.clear();
                        arrayList4.clear();
                        arrayList5.clear();
                    }
                    if (cp9.n(ml0Var.b)) {
                        ei9.a();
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

    public final ArrayList X2() {
        return W2(0, this.t3.size(), 0, false);
    }

    public final boolean X3(defpackage.ml0 r5, boolean r6) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.hl9.X3(ml0, boolean):boolean");
    }

    public final boolean X4() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.hl9.X4():boolean");
    }

    public final void Y1(s67 s67Var) {
        TLRPC.Document F0;
        String str;
        if (s67Var != null && (F0 = s67Var.F0()) != null) {
            uj9 uj9Var = this.R3;
            if (uj9Var != null) {
                uj9Var.d();
            }
            TL_iv.pageBlockAudio pageblockaudio = new TL_iv.pageBlockAudio();
            boolean z = false;
            ml0 ml0Var = new ml0(pageblockaudio, 0, 0);
            n27 n27Var = new n27();
            ml0Var.g = n27Var;
            n27Var.c = true;
            long j = F0.id;
            if (j == 0 || F0.dc_id == 0 || F0.access_hash == 0) {
                z = true;
            }
            if (z) {
                TLRPC.Message message = s67Var.k;
                if (message != null) {
                    str = message.attachPath;
                } else {
                    str = null;
                }
                if (TextUtils.isEmpty(str)) {
                    return;
                }
                n27 n27Var2 = ml0Var.g;
                n27Var2.i = F0;
                n27Var2.e = str;
                n27Var2.a = (byte) 1;
                n27Var2.f = 0.0f;
            } else {
                n27Var.h = F0;
                n27Var.i = F0;
                n27Var.a = (byte) 2;
                pageblockaudio.audio_id = j;
            }
            s3(ml0Var);
            if (z) {
                n27 n27Var3 = ml0Var.g;
                String str2 = n27Var3.e;
                IdentityHashMap identityHashMap = this.h4;
                km9 km9Var = (km9) identityHashMap.remove(n27Var3);
                if (km9Var != null) {
                    km9Var.b();
                }
                km9 km9Var2 = new km9(this.n3, str2, F0, new tk9(this, n27Var3, ml0Var));
                identityHashMap.put(n27Var3, km9Var2);
                km9Var2.d();
            }
            uj9 uj9Var2 = this.R3;
            if (uj9Var2 != null) {
                uj9Var2.h();
            }
            this.p3.onContentChanged();
        }
    }

    public final boolean Y2() {
        ml0 ml0Var;
        ArrayList arrayList = this.t3;
        if (arrayList.isEmpty()) {
            ml0Var = null;
        } else {
            ml0Var = (ml0) b10.g(1, arrayList);
        }
        if (ml0Var != null && !C3(ml0Var.b) && !ml0Var.i && !v3(ml0Var) && !I2(ml0Var.b)) {
            if (!(E1(ml0Var) instanceof cp9)) {
                return false;
            }
            c3(ml0Var);
            return true;
        }
        uj9 uj9Var = this.R3;
        if (uj9Var != null) {
            uj9Var.d();
        }
        ml0 ml0Var2 = new ml0(new TL_iv.pageBlockParagraph(), 0, 0);
        arrayList.add(ml0Var2);
        this.g3.O(false);
        uj9 uj9Var2 = this.R3;
        if (uj9Var2 != null) {
            uj9Var2.h();
        }
        post(new bk9(this, ml0Var2, (byte) 20));
        return true;
    }

    public final void Y3() {
        if (this.Q3) {
            return;
        }
        uj9 uj9Var = this.R3;
        if (uj9Var != null) {
            uj9Var.h();
        }
        this.p3.f();
        r4();
    }

    public final boolean Y4(android.view.View r10, float r11, float r12) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.hl9.Y4(android.view.View, float, float):boolean");
    }

    public final void Z1(String str) {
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
            a2(tL_document, str);
        }
    }

    public final void Z2(ml0 ml0Var, boolean z) {
        int i;
        View E1 = E1(ml0Var);
        if (E1 instanceof ho9) {
            vi9 vi9Var = ((ho9) E1).r;
            vi9Var.O();
            if (z) {
                i = vi9Var.length();
            } else {
                i = 0;
            }
            vi9Var.setSelection(i);
            return;
        }
        a3(ml0Var, z);
    }

    public final void Z3() {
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
        int A5;
        vi9 S4;
        int length5;
        int g5;
        int A6;
        boolean J3 = J3();
        vk9 vk9Var = this.v3;
        if (J3) {
            int i = vk9Var.p0;
            int i2 = vk9Var.q0;
            if (i2 == vk9Var.t0 && (S4 = S4(i, i2)) != null && (g5 = mk9.g(vk9Var.r0, vk9Var.u0, (length5 = S4.length()), 0)) < (A6 = ow6.A(vk9Var.r0, vk9Var.u0, length5, 0))) {
                uj9 uj9Var = this.R3;
                if (uj9Var != null) {
                    uj9Var.d();
                }
                if (ep9.h(S4.getText(), g5, A6)) {
                    ep9.n(S4.getText(), g5, A6);
                    S4.f();
                    i4(i, i2);
                    uj9 uj9Var2 = this.R3;
                    if (uj9Var2 != null) {
                        uj9Var2.h();
                    }
                    r4();
                }
                S4.V1 = g5;
                S4.W1 = A6;
                S4.C();
            }
        } else if (w3()) {
            int i3 = vk9Var.p0;
            vi9 G2 = G2(i3);
            if (G2 != null && (g4 = mk9.g(vk9Var.r0, vk9Var.u0, (length4 = G2.length()), 0)) < (A5 = ow6.A(vk9Var.r0, vk9Var.u0, length4, 0))) {
                uj9 uj9Var3 = this.R3;
                if (uj9Var3 != null) {
                    uj9Var3.d();
                }
                if (ep9.h(G2.getText(), g4, A5)) {
                    ep9.n(G2.getText(), g4, A5);
                    G2.f();
                    g4(i3);
                    uj9 uj9Var4 = this.R3;
                    if (uj9Var4 != null) {
                        uj9Var4.h();
                    }
                    r4();
                }
                G2.V1 = g4;
                G2.W1 = A5;
                G2.C();
            }
        } else if (u3()) {
            int i4 = vk9Var.p0;
            vi9 q2 = q2(i4);
            if (q2 != null && (g3 = mk9.g(vk9Var.r0, vk9Var.u0, (length3 = q2.length()), 0)) < (A3 = ow6.A(vk9Var.r0, vk9Var.u0, length3, 0))) {
                uj9 uj9Var5 = this.R3;
                if (uj9Var5 != null) {
                    uj9Var5.d();
                }
                if (ep9.h(q2.getText(), g3, A3)) {
                    ep9.n(q2.getText(), g3, A3);
                    q2.f();
                    f4(i4);
                    uj9 uj9Var6 = this.R3;
                    if (uj9Var6 != null) {
                        uj9Var6.h();
                    }
                    r4();
                }
                q2.V1 = g3;
                q2.W1 = A3;
                q2.C();
            }
        } else if (E3()) {
            int i5 = vk9Var.p0;
            vi9 m4 = m4(i5);
            if (m4 != null && (g2 = mk9.g(vk9Var.r0, vk9Var.u0, (length2 = m4.length()), 0)) < (A2 = ow6.A(vk9Var.r0, vk9Var.u0, length2, 0))) {
                uj9 uj9Var7 = this.R3;
                if (uj9Var7 != null) {
                    uj9Var7.d();
                }
                if (ep9.h(m4.getText(), g2, A2)) {
                    ep9.n(m4.getText(), g2, A2);
                    m4.f();
                    h4(i5);
                    uj9 uj9Var8 = this.R3;
                    if (uj9Var8 != null) {
                        uj9Var8.h();
                    }
                    r4();
                }
                m4.V1 = g2;
                m4.W1 = A2;
                m4.C();
            }
        } else {
            cp9 K4 = K4();
            if (K4 == null || (g = mk9.g(vk9Var.r0, vk9Var.u0, (length = K4.getEditText().length()), 0)) >= (A = ow6.A(vk9Var.r0, vk9Var.u0, length, 0))) {
                return;
            }
            uj9 uj9Var9 = this.R3;
            if (uj9Var9 != null) {
                uj9Var9.d();
            }
            if (ep9.h(K4.getEditText().getText(), g, A)) {
                ep9.n(K4.getEditText().getText(), g, A);
                K4.getEditText().f();
                K4.w();
                uj9 uj9Var10 = this.R3;
                if (uj9Var10 != null) {
                    uj9Var10.h();
                }
                r4();
            }
            vi9 editText = K4.getEditText();
            editText.V1 = g;
            editText.W1 = A;
            K4.getEditText().C();
        }
    }

    public final void Z4(ml0 ml0Var, TL_iv.PageBlock pageBlock, int i, int i2, boolean z, boolean z2) {
        Editable z3;
        if (ml0Var == null) {
            ml0Var = c5();
        }
        ml0 ml0Var2 = ml0Var;
        if (ml0Var2 != null && pageBlock != null) {
            ArrayList arrayList = this.t3;
            if (arrayList.indexOf(ml0Var2) >= 0 && !v3(ml0Var2) && !ml0Var2.i) {
                TL_iv.PageBlock pageBlock2 = ml0Var2.b;
                if (pageBlock != pageBlock2 && y3(pageBlock2) && y3(pageBlock)) {
                    cp9 s2 = s2(arrayList.indexOf(ml0Var2));
                    if (s2 != null) {
                        z3 = s2.getEditText().getText();
                    } else {
                        z3 = cp9.z(ml0Var2.b);
                    }
                    cp9.b(pageBlock, z3);
                    TL_iv.RichText h = cp9.h(ml0Var2.b);
                    if (h != null && cp9.h(pageBlock) != null) {
                        if (pageBlock instanceof TL_iv.pageBlockBlockquote) {
                            ((TL_iv.pageBlockBlockquote) pageBlock).caption = h;
                        } else if (pageBlock instanceof TL_iv.pageBlockPullquote) {
                            ((TL_iv.pageBlockPullquote) pageBlock).caption = h;
                        }
                    }
                }
                W4(ml0Var2, pageBlock, i, i2, z, z2);
            }
        }
    }

    public final void a2(TLRPC.Document document, String str) {
        if (document != null) {
            uj9 uj9Var = this.R3;
            if (uj9Var != null) {
                uj9Var.d();
            }
            TL_iv.pageBlockDocument pageblockdocument = new TL_iv.pageBlockDocument();
            boolean z = false;
            ml0 ml0Var = new ml0(pageblockdocument, 0, 0);
            n27 n27Var = new n27();
            ml0Var.g = n27Var;
            n27Var.d = true;
            long j = document.id;
            if (j == 0 || document.dc_id == 0 || document.access_hash == 0) {
                z = true;
            }
            if (z) {
                if (!TextUtils.isEmpty(str) && bq1.t(str)) {
                    n27 n27Var2 = ml0Var.g;
                    n27Var2.h = document;
                    n27Var2.e = str;
                    n27Var2.a = (byte) 1;
                    n27Var2.f = 0.0f;
                } else {
                    return;
                }
            } else {
                n27Var.h = document;
                n27Var.a = (byte) 2;
                pageblockdocument.document_id = j;
            }
            s3(ml0Var);
            if (z) {
                n27 n27Var3 = ml0Var.g;
                IdentityHashMap identityHashMap = this.h4;
                km9 km9Var = (km9) identityHashMap.remove(n27Var3);
                if (km9Var != null) {
                    km9Var.b();
                }
                km9 km9Var2 = new km9(this.n3, str, document, new sk9(this, n27Var3, ml0Var, str));
                identityHashMap.put(n27Var3, km9Var2);
                km9Var2.d();
            }
            uj9 uj9Var2 = this.R3;
            if (uj9Var2 != null) {
                uj9Var2.h();
            }
            this.p3.onContentChanged();
        }
    }

    public final void a3(ml0 ml0Var, boolean z) {
        View E1 = E1(ml0Var);
        if (E1 instanceof po9) {
            po9 po9Var = (po9) E1;
            vi9 vi9Var = po9Var.r;
            amb ambVar = po9Var.G;
            if (ambVar != null) {
                if (!z) {
                    vi9Var.O();
                    vi9Var.setSelection(0);
                    return;
                } else if (!ambVar.g.isEmpty()) {
                    so9 m = po9Var.w.m((TL_iv.pageTableCell) b10.g(1, po9Var.G.g));
                    if (m != null) {
                        vi9 vi9Var2 = m.a;
                        vi9Var2.O();
                        vi9Var2.setSelection(vi9Var2.length());
                        return;
                    }
                    return;
                } else {
                    return;
                }
            }
            return;
        }
        if (z && (E1 instanceof cp9)) {
            cp9 cp9Var = (cp9) E1;
            if (cp9Var.l()) {
                cp9Var.f();
                return;
            }
        }
        vi9 Q3 = Q3(E1);
        if (Q3 == null) {
            b3(ml0Var);
            return;
        }
        Q3.O();
        if (z) {
            Q3.setSelection(Q3.length());
        }
    }

    public final void a4(int i) {
        int i2;
        uj9 uj9Var;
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
        uj9 uj9Var2;
        int i10;
        int i11;
        int i12;
        vk9 vk9Var = this.v3;
        if (vk9Var != null && vk9Var.w()) {
            boolean J3 = J3();
            fl9 fl9Var = this.p3;
            int i13 = 0;
            if (J3) {
                int i14 = vk9Var.p0;
                int i15 = vk9Var.q0;
                int i16 = vk9Var.t0;
                int i17 = vk9Var.r0;
                int i18 = vk9Var.u0;
                boolean I3 = I3(i, i14, i15, i17, i16, i18);
                if (!I3) {
                    i9 = u2(i);
                } else {
                    i9 = 0;
                }
                uj9 uj9Var3 = this.R3;
                if (uj9Var3 != null) {
                    uj9Var3.d();
                }
                this.Q3 = true;
                int i19 = i15;
                boolean z5 = false;
                while (i19 <= i16) {
                    vi9 S4 = S4(i14, i19);
                    if (S4 == null) {
                        i12 = i15;
                    } else {
                        int length4 = S4.length();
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
                            if (!I3) {
                                if (i9 != 0) {
                                    S4.b(i9, max, max2);
                                }
                                S4.a(i, max, max2);
                            } else {
                                S4.b(i, max, max2);
                            }
                            S4.f();
                            S4.requestLayout();
                            i4(i14, i19);
                            z5 = true;
                        }
                    }
                    i19++;
                    i15 = i12;
                }
                this.Q3 = false;
                if (z5 && (uj9Var2 = this.R3) != null) {
                    uj9Var2.h();
                }
                fl9Var.f();
                if (z5) {
                    r4();
                }
            } else if (w3()) {
                int i21 = vk9Var.p0;
                vi9 G2 = G2(i21);
                if (G2 != null && (g3 = mk9.g(vk9Var.r0, vk9Var.u0, (length3 = G2.length()), 0)) < (A3 = ow6.A(vk9Var.r0, vk9Var.u0, length3, 0))) {
                    if ((G2.c(g3, A3) & i) == 0) {
                        z4 = true;
                    } else {
                        z4 = false;
                    }
                    uj9 uj9Var4 = this.R3;
                    if (uj9Var4 != null) {
                        uj9Var4.d();
                    }
                    this.Q3 = true;
                    if (z4) {
                        int u2 = u2(i);
                        if (u2 != 0) {
                            G2.b(u2, g3, A3);
                        }
                        G2.a(i, g3, A3);
                    } else {
                        G2.b(i, g3, A3);
                    }
                    this.Q3 = false;
                    g4(i21);
                    G2.f();
                    G2.requestLayout();
                    uj9 uj9Var5 = this.R3;
                    if (uj9Var5 != null) {
                        uj9Var5.h();
                    }
                    fl9Var.f();
                    r4();
                }
            } else if (u3()) {
                int i22 = vk9Var.p0;
                vi9 q2 = q2(i22);
                if (q2 != null && (g2 = mk9.g(vk9Var.r0, vk9Var.u0, (length2 = q2.length()), 0)) < (A2 = ow6.A(vk9Var.r0, vk9Var.u0, length2, 0))) {
                    if ((q2.c(g2, A2) & i) == 0) {
                        z3 = true;
                    } else {
                        z3 = false;
                    }
                    if (z3) {
                        i8 = u2(i);
                    } else {
                        i8 = 0;
                    }
                    uj9 uj9Var6 = this.R3;
                    if (uj9Var6 != null) {
                        uj9Var6.d();
                    }
                    this.Q3 = true;
                    if (z3) {
                        if (i8 != 0) {
                            q2.b(i8, g2, A2);
                        }
                        q2.a(i, g2, A2);
                    } else {
                        q2.b(i, g2, A2);
                    }
                    q2.f();
                    q2.requestLayout();
                    f4(i22);
                    this.Q3 = false;
                    uj9 uj9Var7 = this.R3;
                    if (uj9Var7 != null) {
                        uj9Var7.h();
                    }
                    fl9Var.f();
                    r4();
                }
            } else {
                boolean E3 = E3();
                int i23 = vk9Var.p0;
                if (E3) {
                    vi9 m4 = m4(i23);
                    if (m4 != null && (g = mk9.g(vk9Var.r0, vk9Var.u0, (length = m4.length()), 0)) < (A = ow6.A(vk9Var.r0, vk9Var.u0, length, 0))) {
                        if ((m4.c(g, A) & i) == 0) {
                            z2 = true;
                        } else {
                            z2 = false;
                        }
                        if (z2) {
                            i7 = u2(i);
                        } else {
                            i7 = 0;
                        }
                        uj9 uj9Var8 = this.R3;
                        if (uj9Var8 != null) {
                            uj9Var8.d();
                        }
                        this.Q3 = true;
                        if (z2) {
                            if (i7 != 0) {
                                m4.b(i7, g, A);
                            }
                            m4.a(i, g, A);
                        } else {
                            m4.b(i, g, A);
                        }
                        m4.f();
                        m4.requestLayout();
                        h4(i23);
                        this.Q3 = false;
                        uj9 uj9Var9 = this.R3;
                        if (uj9Var9 != null) {
                            uj9Var9.h();
                        }
                        fl9Var.f();
                        r4();
                        return;
                    }
                    return;
                }
                int i24 = vk9Var.s0;
                int i25 = vk9Var.r0;
                int i26 = vk9Var.u0;
                if (i23 >= 0 && i24 >= 0 && i24 >= i23 && i24 < this.x4.size()) {
                    int i27 = i;
                    boolean H3 = H3(i27, i23, i25, i24, i26);
                    boolean z6 = !H3;
                    if (!H3) {
                        i2 = u2(i27);
                    } else {
                        i2 = 0;
                    }
                    uj9 uj9Var10 = this.R3;
                    if (uj9Var10 != null) {
                        uj9Var10.d();
                    }
                    this.Q3 = true;
                    boolean z7 = false;
                    int i28 = i23;
                    while (i28 <= i24) {
                        ml0 C4 = C4(i28);
                        if (C4 != null) {
                            TL_iv.PageBlock pageBlock = C4.b;
                            if (y3(pageBlock) && !(pageBlock instanceof TL_iv.pageBlockPreformatted)) {
                                int f2 = f2(i28);
                                if (i28 == i23) {
                                    i4 = i25;
                                } else {
                                    i4 = i13;
                                }
                                z = z7;
                                if (i28 == i24) {
                                    i5 = i26;
                                } else {
                                    i5 = f2;
                                }
                                int max3 = Math.max(i13, Math.min(i4, f2));
                                int max4 = Math.max(i13, Math.min(i5, f2));
                                if (max3 >= max4) {
                                    i3 = i2;
                                    z7 = z;
                                    i28++;
                                    i27 = i;
                                    i2 = i3;
                                    i13 = 0;
                                } else {
                                    cp9 s2 = s2(i28);
                                    if (s2 != null) {
                                        nn4 styleDelegate = s2.getStyleDelegate();
                                        if (!H3) {
                                            if (i2 != 0) {
                                                styleDelegate.b(i2, max3, max4);
                                            }
                                            styleDelegate.a(i27, max3, max4);
                                        } else {
                                            styleDelegate.b(i27, max3, max4);
                                        }
                                        s2.getEditText().f();
                                        s2.getEditText().requestLayout();
                                        s2.w();
                                        i3 = i2;
                                    } else {
                                        SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder(cp9.z(C4.b));
                                        if (!H3 && i2 != 0) {
                                            i3 = i2;
                                            i6 = max3;
                                            ep9.o(spannableStringBuilder2, i6, max4, i3, false, null);
                                            spannableStringBuilder = spannableStringBuilder2;
                                        } else {
                                            i3 = i2;
                                            spannableStringBuilder = spannableStringBuilder2;
                                            i6 = max3;
                                        }
                                        ep9.o(spannableStringBuilder, i6, max4, i27, z6, null);
                                        cp9.b(C4.b, spannableStringBuilder);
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
                    if (z8 && (uj9Var = this.R3) != null) {
                        uj9Var.h();
                    }
                    fl9Var.f();
                    if (z8) {
                        r4();
                    }
                }
            }
        }
    }

    public final void a5(ml0 ml0Var, TL_iv.PageBlock pageBlock) {
        if (ml0Var == null) {
            ml0Var = c5();
        }
        ml0 ml0Var2 = ml0Var;
        if (ml0Var2 == null) {
            return;
        }
        Z4(ml0Var2, pageBlock, ml0Var2.c, ml0Var2.d, ml0Var2.e, ml0Var2.f);
    }

    public final void b2(Uri uri) {
        boolean contains;
        if (uri != null) {
            ml0 ml0Var = this.j4;
            String str = null;
            this.j4 = null;
            Context context = getContext();
            if (context == null) {
                return;
            }
            try {
                str = context.getContentResolver().getType(uri);
            } catch (Exception e) {
                fd4.g(e, true);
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
            Utilities.e.c(new j45(this, uri, z, str2, i, ml0Var));
        }
    }

    public final void b3(ml0 ml0Var) {
        View E1 = E1(ml0Var);
        if (E1 instanceof cp9) {
            ((cp9) E1).A();
        } else if (E1 instanceof ji9) {
            ((ji9) E1).d.O();
        }
    }

    public final void b4(android.view.View r11) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.hl9.b4(android.view.View):void");
    }

    public final void b5(ml0 ml0Var, int i) {
        int i2;
        boolean z;
        boolean z2;
        if (ml0Var == null) {
            ml0Var = c5();
        }
        ml0 ml0Var2 = ml0Var;
        if (ml0Var2 == null) {
            return;
        }
        if (i == 0) {
            Z4(ml0Var2, ml0Var2.b, 0, 0, false, false);
            return;
        }
        int max = Math.max(1, ml0Var2.c);
        if (i == 2) {
            i2 = Math.max(1, ml0Var2.d);
        } else {
            i2 = 0;
        }
        if (i == 3) {
            z = true;
        } else {
            z = false;
        }
        TL_iv.PageBlock pageBlock = ml0Var2.b;
        if (!(pageBlock instanceof TL_iv.pageBlockParagraph)) {
            pageBlock = new TL_iv.pageBlockParagraph();
        }
        if (z && ml0Var2.f) {
            z2 = true;
        } else {
            z2 = false;
        }
        Z4(ml0Var2, pageBlock, max, i2, z, z2);
    }

    public final void c2(lq6 lq6Var) {
        TL_iv.PageBlock pageblockvideo;
        hl9 hl9Var;
        String str = lq6Var.h;
        if (str == null) {
            str = lq6Var.I;
        }
        String str2 = str;
        if (TextUtils.isEmpty(str2)) {
            return;
        }
        uj9 uj9Var = this.R3;
        if (uj9Var != null) {
            uj9Var.d();
        }
        boolean c = gm9.c(lq6Var);
        if (!lq6Var.b && !c) {
            pageblockvideo = new TL_iv.pageBlockPhoto();
        } else {
            pageblockvideo = new TL_iv.pageBlockVideo();
        }
        ml0 ml0Var = new ml0(pageblockvideo, 0, 0);
        ml0Var.g = S3(lq6Var, str2);
        s3(ml0Var);
        n27 n27Var = ml0Var.g;
        if (c) {
            P4(ml0Var, n27Var, lq6Var);
            hl9Var = this;
        } else {
            hl9Var = this;
            hl9Var.Q4(ml0Var, n27Var, str2, lq6Var.b, lq6Var.F, lq6Var.G, lq6Var.E);
        }
        uj9 uj9Var2 = hl9Var.R3;
        if (uj9Var2 != null) {
            uj9Var2.h();
        }
        hl9Var.p3.onContentChanged();
    }

    public final void c3(ml0 ml0Var) {
        View E1 = E1(ml0Var);
        if (E1 instanceof cp9) {
            cp9 cp9Var = (cp9) E1;
            cp9Var.A();
            vi9 editText = cp9Var.getEditText();
            editText.setSelection(editText.length());
        } else if (E1 instanceof ji9) {
            ji9 ji9Var = (ji9) E1;
            ji9Var.d.O();
            vi9 editText2 = ji9Var.getEditText();
            editText2.setSelection(editText2.length());
        }
    }

    public final void c4() {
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
        int A5;
        vi9 S4;
        int length5;
        int g5;
        int A6;
        boolean J3 = J3();
        fl9 fl9Var = this.p3;
        vk9 vk9Var = this.v3;
        if (J3) {
            int i = vk9Var.p0;
            int i2 = vk9Var.q0;
            if (i2 == vk9Var.t0 && (S4 = S4(i, i2)) != null && (g5 = mk9.g(vk9Var.r0, vk9Var.u0, (length5 = S4.length()), 0)) < (A6 = ow6.A(vk9Var.r0, vk9Var.u0, length5, 0))) {
                boolean h = ep9.h(S4.getText(), g5, A6);
                uj9 uj9Var = this.R3;
                if (h) {
                    if (uj9Var != null) {
                        uj9Var.d();
                    }
                    ep9.n(S4.getText(), g5, A6);
                    S4.f();
                    i4(i, i2);
                    uj9 uj9Var2 = this.R3;
                    if (uj9Var2 != null) {
                        uj9Var2.h();
                    }
                    fl9Var.f();
                    r4();
                    return;
                }
                if (uj9Var != null) {
                    uj9Var.d();
                }
                if (ep9.g(S4.getText(), g5, A6)) {
                    ep9.m(S4.getText(), g5, A6);
                    S4.f();
                    i4(i, i2);
                    uj9 uj9Var3 = this.R3;
                    if (uj9Var3 != null) {
                        uj9Var3.h();
                    }
                    r4();
                }
                S4.V1 = g5;
                S4.W1 = A6;
                m3(false);
                I4(S4);
            }
        } else if (w3()) {
            int i3 = vk9Var.p0;
            vi9 G2 = G2(i3);
            if (G2 != null && (g4 = mk9.g(vk9Var.r0, vk9Var.u0, (length4 = G2.length()), 0)) < (A5 = ow6.A(vk9Var.r0, vk9Var.u0, length4, 0))) {
                boolean h2 = ep9.h(G2.getText(), g4, A5);
                uj9 uj9Var4 = this.R3;
                if (h2) {
                    if (uj9Var4 != null) {
                        uj9Var4.d();
                    }
                    ep9.n(G2.getText(), g4, A5);
                    G2.f();
                    g4(i3);
                    uj9 uj9Var5 = this.R3;
                    if (uj9Var5 != null) {
                        uj9Var5.h();
                    }
                    fl9Var.f();
                    r4();
                    return;
                }
                if (uj9Var4 != null) {
                    uj9Var4.d();
                }
                if (ep9.g(G2.getText(), g4, A5)) {
                    ep9.m(G2.getText(), g4, A5);
                    G2.f();
                    g4(i3);
                    uj9 uj9Var6 = this.R3;
                    if (uj9Var6 != null) {
                        uj9Var6.h();
                    }
                    r4();
                }
                G2.V1 = g4;
                G2.W1 = A5;
                m3(false);
                I4(G2);
            }
        } else if (u3()) {
            int i4 = vk9Var.p0;
            vi9 q2 = q2(i4);
            if (q2 != null && (g3 = mk9.g(vk9Var.r0, vk9Var.u0, (length3 = q2.length()), 0)) < (A3 = ow6.A(vk9Var.r0, vk9Var.u0, length3, 0))) {
                boolean h3 = ep9.h(q2.getText(), g3, A3);
                uj9 uj9Var7 = this.R3;
                if (h3) {
                    if (uj9Var7 != null) {
                        uj9Var7.d();
                    }
                    ep9.n(q2.getText(), g3, A3);
                    q2.f();
                    f4(i4);
                    uj9 uj9Var8 = this.R3;
                    if (uj9Var8 != null) {
                        uj9Var8.h();
                    }
                    fl9Var.f();
                    r4();
                    return;
                }
                if (uj9Var7 != null) {
                    uj9Var7.d();
                }
                if (ep9.g(q2.getText(), g3, A3)) {
                    ep9.m(q2.getText(), g3, A3);
                    q2.f();
                    f4(i4);
                    uj9 uj9Var9 = this.R3;
                    if (uj9Var9 != null) {
                        uj9Var9.h();
                    }
                    r4();
                }
                q2.V1 = g3;
                q2.W1 = A3;
                m3(false);
                I4(q2);
            }
        } else if (E3()) {
            int i5 = vk9Var.p0;
            vi9 m4 = m4(i5);
            if (m4 != null && (g2 = mk9.g(vk9Var.r0, vk9Var.u0, (length2 = m4.length()), 0)) < (A2 = ow6.A(vk9Var.r0, vk9Var.u0, length2, 0))) {
                boolean h4 = ep9.h(m4.getText(), g2, A2);
                uj9 uj9Var10 = this.R3;
                if (h4) {
                    if (uj9Var10 != null) {
                        uj9Var10.d();
                    }
                    ep9.n(m4.getText(), g2, A2);
                    m4.f();
                    h4(i5);
                    uj9 uj9Var11 = this.R3;
                    if (uj9Var11 != null) {
                        uj9Var11.h();
                    }
                    fl9Var.f();
                    r4();
                    return;
                }
                if (uj9Var10 != null) {
                    uj9Var10.d();
                }
                if (ep9.g(m4.getText(), g2, A2)) {
                    ep9.m(m4.getText(), g2, A2);
                    m4.f();
                    h4(i5);
                    uj9 uj9Var12 = this.R3;
                    if (uj9Var12 != null) {
                        uj9Var12.h();
                    }
                    r4();
                }
                m4.V1 = g2;
                m4.W1 = A2;
                m3(false);
                I4(m4);
            }
        } else {
            cp9 K4 = K4();
            if (K4 == null || (g = mk9.g(vk9Var.r0, vk9Var.u0, (length = K4.getEditText().length()), 0)) >= (A = ow6.A(vk9Var.r0, vk9Var.u0, length, 0))) {
                return;
            }
            boolean h5 = ep9.h(K4.getEditText().getText(), g, A);
            uj9 uj9Var13 = this.R3;
            if (h5) {
                if (uj9Var13 != null) {
                    uj9Var13.d();
                }
                ep9.n(K4.getEditText().getText(), g, A);
                K4.getEditText().f();
                K4.w();
                uj9 uj9Var14 = this.R3;
                if (uj9Var14 != null) {
                    uj9Var14.h();
                }
                fl9Var.f();
                r4();
                return;
            }
            if (uj9Var13 != null) {
                uj9Var13.d();
            }
            if (ep9.g(K4.getEditText().getText(), g, A)) {
                ep9.m(K4.getEditText().getText(), g, A);
                K4.getEditText().f();
                K4.w();
                uj9 uj9Var15 = this.R3;
                if (uj9Var15 != null) {
                    uj9Var15.h();
                }
                r4();
            }
            vi9 editText = K4.getEditText();
            editText.V1 = g;
            editText.W1 = A;
            m3(false);
            I4(K4.getEditText());
        }
    }

    public final ml0 c5() {
        vk9 vk9Var;
        int i;
        ml0 O2 = O2();
        if (O2 == null && (vk9Var = this.v3) != null && vk9Var.w() && (i = vk9Var.p0) == vk9Var.s0) {
            return C4(i);
        }
        return O2;
    }

    public final void d2(po9 po9Var) {
        po9 po9Var2 = this.q4;
        if (po9Var2 != null && po9Var2 != po9Var) {
            LinkedHashSet linkedHashSet = po9Var2.I;
            if (!linkedHashSet.isEmpty()) {
                linkedHashSet.clear();
                po9Var2.w.invalidate();
                po9Var2.v();
            }
        }
        this.q4 = po9Var;
        this.K3 = false;
        this.t4 = -1;
        this.s4 = -1;
        po9Var.setCellSelectionListener(this.u4);
        vk9 vk9Var = this.v3;
        if (vk9Var != null && vk9Var.w()) {
            vk9Var.e(false);
        }
        setEditTextsLocked(true);
    }

    public final void d3(ml0 ml0Var) {
        View E1 = E1(ml0Var);
        if (E1 instanceof cp9) {
            cp9 cp9Var = (cp9) E1;
            cp9Var.A();
            cp9Var.getEditText().setSelection(0);
        } else if (E1 instanceof ji9) {
            ji9 ji9Var = (ji9) E1;
            ji9Var.d.O();
            ji9Var.getEditText().setSelection(0);
        }
    }

    public final void d4() {
        vi9 editText;
        Runnable xj9Var;
        int length;
        final int g;
        final int A;
        vk9 vk9Var = this.v3;
        if (vk9Var != null && vk9Var.w()) {
            if (J3()) {
                int i = vk9Var.p0;
                int i2 = vk9Var.q0;
                if (i2 == vk9Var.t0) {
                    editText = S4(i, i2);
                    xj9Var = new ek9(this, i, i2, (byte) 1);
                } else {
                    return;
                }
            } else if (w3()) {
                int i3 = vk9Var.p0;
                editText = G2(i3);
                xj9Var = new wj9(this, i3, (byte) 0);
            } else if (u3()) {
                int i4 = vk9Var.p0;
                editText = q2(i4);
                xj9Var = new wj9(this, i4, (byte) 1);
            } else if (E3()) {
                int i5 = vk9Var.p0;
                editText = m4(i5);
                xj9Var = new wj9(this, i5, (byte) 2);
            } else {
                cp9 K4 = K4();
                if (K4 != null) {
                    editText = K4.getEditText();
                    xj9Var = new xj9(K4, (byte) 0);
                } else {
                    return;
                }
            }
            final vi9 vi9Var = editText;
            final Runnable runnable = xj9Var;
            if (vi9Var != null && (g = mk9.g(vk9Var.r0, vk9Var.u0, (length = vi9Var.length()), 0)) <= (A = ow6.A(vk9Var.r0, vk9Var.u0, length, 0))) {
                Editable text = vi9Var.getText();
                int i6 = mn6.h;
                String str = null;
                if (text != null) {
                    mn6[] mn6VarArr = (mn6[]) text.getSpans(g, A, mn6.class);
                    if (mn6VarArr.length > 0) {
                        str = mn6VarArr[0].a;
                    }
                }
                if (str == null) {
                    str = vi9Var.getText().subSequence(g, A).toString();
                }
                final float L = hm.L(rha.S0 + 4);
                int i7 = brb.G6;
                wqb wqbVar = this.o3;
                final int v0 = brb.v0(i7, wqbVar);
                y82.W(getContext(), str, new rfc() {
                    @Override
                    public final void a(Object obj) {
                        mn6 a;
                        String str2 = (String) obj;
                        hl9 hl9Var = hl9.this;
                        hl9Var.getClass();
                        if (TextUtils.isEmpty(str2) || (a = mn6.a(str2, v0, L)) == null) {
                            return;
                        }
                        uj9 uj9Var = hl9Var.R3;
                        if (uj9Var != null) {
                            uj9Var.d();
                        }
                        vk9 vk9Var2 = hl9Var.v3;
                        if (vk9Var2 != null) {
                            vk9Var2.e(false);
                        }
                        vi9 vi9Var2 = vi9Var;
                        vi9Var2.setLocked(false);
                        SpannableString spannableString = new SpannableString(" ");
                        spannableString.setSpan(a, 0, 1, 33);
                        Editable text2 = vi9Var2.getText();
                        int max = Math.max(0, Math.min(g, text2.length()));
                        text2.replace(max, Math.max(max, Math.min(A, text2.length())), spannableString);
                        runnable.run();
                        uj9 uj9Var2 = hl9Var.R3;
                        if (uj9Var2 != null) {
                            uj9Var2.h();
                        }
                        hl9Var.p3.onContentChanged();
                        int min = Math.min(max + 1, vi9Var2.length());
                        vi9Var2.O();
                        hl9Var.post(new ik9(vi9Var2, min, (byte) 3));
                    }
                }, wqbVar);
            }
        }
    }

    public final void d5(float f, float f2) {
        TL_iv.pageTableCell o;
        po9 po9Var = this.q4;
        if (this.J3 && po9Var != null && this.F3 == po9Var && (o = po9Var.o((int) ((f - po9Var.getLeft()) - getLeft()), (int) ((f2 - po9Var.getTop()) - getTop()))) != null && o != this.M3) {
            this.M3 = o;
            po9Var.y(this.L3, o);
        }
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        ArrayList arrayList;
        int i;
        Long l;
        ml0 ml0Var;
        View view;
        Long l2;
        int i2;
        int i3;
        ArrayList arrayList2;
        ml0 ml0Var2;
        ml0 ml0Var3;
        float f;
        ml0 ml0Var4;
        boolean z;
        ml0 ml0Var5;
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
                    ml0Var5 = (ml0) arrayList.get(S);
                } else {
                    ml0Var5 = null;
                }
                if (ml0Var5 != null) {
                    ArrayList arrayList3 = ml0Var5.k;
                    if (arrayList3.size() > i5) {
                        i5 = arrayList3.size();
                    }
                }
                i4++;
            }
            if (i5 != 0) {
                if (this.y4 == null) {
                    td9 td9Var = new td9(this);
                    this.y4 = td9Var;
                    td9Var.a(null, null, null, this.o3, 1);
                    x0f.a(this.y4, this.o3);
                }
                int i6 = 0;
                while (i6 < i5) {
                    float f2 = 0.0f;
                    long j = 0;
                    int i7 = 0;
                    boolean z2 = false;
                    ml0 ml0Var6 = null;
                    ml0 ml0Var7 = null;
                    float f3 = 1.0f;
                    float f4 = 0.0f;
                    while (i7 <= childCount) {
                        if (i7 < childCount) {
                            View childAt = getChildAt(i7);
                            int S2 = RecyclerView.S(childAt);
                            if (S2 >= 0 && S2 < arrayList.size()) {
                                ml0Var = (ml0) arrayList.get(S2);
                            } else {
                                ml0Var = null;
                            }
                            if (ml0Var != null) {
                                ArrayList arrayList4 = ml0Var.k;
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
                            ml0Var = null;
                            view = null;
                        }
                        if (z2 && (l == null || l.longValue() != j)) {
                            int n4 = n4(i6, ml0Var6, true);
                            l2 = l;
                            int n42 = n4(i6, ml0Var7, false);
                            if (f4 - f2 <= hm.L(4.0f)) {
                                i2 = i6;
                                i3 = i5;
                                arrayList2 = arrayList;
                            } else {
                                int L = hm.L(16.0f) * i6;
                                i2 = i6;
                                int L2 = hm.L(16.0f) + L;
                                i3 = i5;
                                arrayList2 = arrayList;
                                int x = ow6.x(16.0f, getWidth(), L);
                                if (x - L2 > hm.L(8.0f)) {
                                    float floor = (float) Math.floor(rha.U0 / 3.0f);
                                    RectF rectF = hm.P;
                                    rectF.set(L2, n4 + f2, x, f4 - n42);
                                    ml0Var2 = ml0Var6;
                                    ml0Var3 = ml0Var7;
                                    this.y4.c(floor, floor, floor, f3, canvas, rectF);
                                    f = f3;
                                    this.y4.f(canvas, rectF, f);
                                    z2 = false;
                                }
                            }
                            ml0Var2 = ml0Var6;
                            ml0Var3 = ml0Var7;
                            f = f3;
                            z2 = false;
                        } else {
                            l2 = l;
                            i2 = i6;
                            i3 = i5;
                            arrayList2 = arrayList;
                            ml0Var2 = ml0Var6;
                            ml0Var3 = ml0Var7;
                            f = f3;
                        }
                        if (view != null && l2 != null) {
                            if (!z2) {
                                j = l2.longValue();
                                f2 = Float.MAX_VALUE;
                                f4 = -3.4028235E38f;
                                ml0Var4 = ml0Var;
                                z = true;
                                f = 1.0f;
                            } else {
                                ml0Var4 = ml0Var2;
                                z = z2;
                            }
                            if (ml0Var != null && ml0Var == this.a4) {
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
                            ml0Var7 = ml0Var;
                        } else {
                            ml0Var7 = ml0Var3;
                            f3 = f;
                            ml0Var4 = ml0Var2;
                        }
                        i7++;
                        ml0Var6 = ml0Var4;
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

    public final yk9 e2() {
        int i;
        int i2;
        vk9 vk9Var = this.v3;
        if (vk9Var != null && vk9Var.w() && !E3()) {
            ml0 C4 = C4(vk9Var.p0);
            ArrayList arrayList = this.t3;
            int indexOf = arrayList.indexOf(C4);
            int indexOf2 = arrayList.indexOf(C4(vk9Var.s0));
            if (indexOf >= 0 && indexOf2 >= 0) {
                if (indexOf > indexOf2) {
                    i2 = indexOf;
                    i = indexOf2;
                } else {
                    i = indexOf;
                    i2 = indexOf2;
                }
                for (int i3 = i; i3 <= i2; i3++) {
                    ml0 ml0Var = (ml0) arrayList.get(i3);
                    if (ml0Var.i || v3(ml0Var)) {
                        return null;
                    }
                }
                return new yk9(this, i, i2, vk9Var.r0, vk9Var.u0);
            }
            return null;
        }
        return null;
    }

    public final void e4() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.hl9.e4():void");
    }

    public final void e5() {
        cp9 cp9Var;
        ml0 ml0Var;
        zo9 zo9Var;
        fa9 itemAnimator = getItemAnimator();
        setItemAnimator(null);
        this.g3.O(true);
        for (int i = 0; i < getChildCount(); i++) {
            View childAt = getChildAt(i);
            if ((childAt instanceof cp9) && (ml0Var = (cp9Var = (cp9) childAt).y) != null && (zo9Var = cp9Var.E) != null) {
                cp9Var.d(ml0Var, zo9Var, cp9Var.F);
            }
        }
        post(new ck9(this, itemAnimator, (byte) 0));
    }

    public final int f2(int i) {
        vi9 G2 = G2(i);
        if (G2 != null) {
            return G2.length();
        }
        cp9 s2 = s2(i);
        if (s2 != null) {
            return s2.getEditText().length();
        }
        ml0 C4 = C4(i);
        if (C4 == null) {
            return 0;
        }
        return cp9.y(C4.b).length();
    }

    public final boolean f3(android.view.KeyEvent r27) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.hl9.f3(android.view.KeyEvent):boolean");
    }

    public final void f4(int i) {
        View E4 = E4(i);
        if (E4 instanceof bi9) {
            ((bi9) E4).b();
        }
    }

    public final void f5(ml0 ml0Var, String str) {
        ml0 ml0Var2;
        if (ml0Var != null) {
            TL_iv.PageBlock pageBlock = ml0Var.b;
            if (pageBlock instanceof TL_iv.pageBlockPreformatted) {
                TL_iv.pageBlockPreformatted pageblockpreformatted = (TL_iv.pageBlockPreformatted) pageBlock;
                if (!TextUtils.equals(pageblockpreformatted.language, str)) {
                    uj9 uj9Var = this.R3;
                    if (uj9Var != null) {
                        uj9Var.d();
                    }
                    pageblockpreformatted.language = str;
                    cp9 s2 = s2(this.t3.indexOf(ml0Var));
                    if (s2 != null && (ml0Var2 = s2.y) != null) {
                        s2.J(ml0Var2.b, true);
                        s2.I = null;
                        s2.B();
                    }
                    uj9 uj9Var2 = this.R3;
                    if (uj9Var2 != null) {
                        uj9Var2.h();
                    }
                }
            }
        }
    }

    public final TL_iv.RichMessage g2() {
        if (i3()) {
            ArrayList<TL_iv.PageBlock> X2 = X2();
            if (X2.isEmpty()) {
                return null;
            }
            TL_iv.RichMessage richMessage = new TL_iv.RichMessage();
            richMessage.blocks = X2;
            richMessage.photos = z2();
            richMessage.documents = w2();
            return richMessage;
        }
        return null;
    }

    public final boolean g3(android.view.MotionEvent r14) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.hl9.g3(android.view.MotionEvent):boolean");
    }

    public final void g4(int i) {
        ml0 C4 = C4(i);
        vi9 G2 = G2(i);
        if (v3(C4) && G2 != null) {
            ((TL_iv.pageBlockDetails) C4.b).title = ep9.f(G2.getText());
        }
    }

    public vi9 getFocusedEditTextOrNull() {
        View findFocus = findFocus();
        if (findFocus instanceof vi9) {
            return (vi9) findFocus;
        }
        return null;
    }

    public wl9 getMapDelegate() {
        return this.l4;
    }

    public View getOverlayView() {
        return this.w3;
    }

    public cpb getTextSelectionHelper() {
        return this.v3;
    }

    public final TL_iv.PageBlock h2(int i, int i2, int i3, int i4, boolean z, int[] iArr) {
        TL_iv.pageBlockList pageblocklist;
        TL_iv.pageBlockOrderedList pageblockorderedlist;
        int i5;
        TL_iv.RichText richText;
        int i6;
        ml0 ml0Var;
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
            hl9 hl9Var = this;
            ArrayList arrayList2 = hl9Var.t3;
            ml0 ml0Var2 = (ml0) arrayList2.get(i9);
            if (ml0Var2.k.size() > i8 || (i5 = ml0Var2.c) < i2) {
                break;
            }
            if (i5 == i2) {
                if (ml0Var2.d > 0) {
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
            boolean C3 = C3(ml0Var2.b);
            if (!C3) {
                TL_iv.PageBlock pageBlock = ml0Var2.b;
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
            if (C3) {
                H2(ml0Var2, arrayList3);
            }
            while (i11 < i7) {
                ml0 ml0Var3 = (ml0) arrayList2.get(i11);
                if (ml0Var3.k.size() > i8) {
                    break;
                }
                ml0Var = ml0Var2;
                int i12 = ml0Var3.c;
                if (i12 >= i2) {
                    if (i12 == i2) {
                        if (C3(ml0Var3.b)) {
                            H2(ml0Var3, arrayList3);
                            i11++;
                            ml0Var2 = ml0Var;
                        }
                    } else {
                        if (ml0Var3.d > 0) {
                            richText2 = richText;
                            z2 = true;
                        } else {
                            richText2 = richText;
                            z2 = false;
                        }
                        ArrayList arrayList4 = arrayList3;
                        int[] iArr2 = {i11};
                        hl9 hl9Var2 = hl9Var;
                        i6 = i11;
                        arrayList = arrayList4;
                        TL_iv.PageBlock h2 = hl9Var2.h2(i6, i12, i7, i8, z2, iArr2);
                        if (h2 != null) {
                            arrayList.add(h2);
                        }
                        i11 = iArr2[0];
                        if (i11 <= i6) {
                            break;
                        }
                        hl9Var = this;
                        i7 = i3;
                        i8 = i4;
                        richText = richText2;
                        ml0Var2 = ml0Var;
                        arrayList3 = arrayList;
                    }
                }
                i6 = i11;
                break;
            }
            i6 = i11;
            ml0Var = ml0Var2;
            richText2 = richText;
            arrayList = arrayList3;
            if (!C3 && arrayList.isEmpty()) {
                if (z) {
                    TL_iv.TL_pageListOrderedItemText tL_pageListOrderedItemText = new TL_iv.TL_pageListOrderedItemText();
                    tL_pageListOrderedItemText.num = bq1.n(i10, ".");
                    tL_pageListOrderedItemText.text = richText2;
                    tL_pageListOrderedItemText.checkbox = ml0Var.e;
                    tL_pageListOrderedItemText.checked = ml0Var.f;
                    pageblockorderedlist.items.add(tL_pageListOrderedItemText);
                } else {
                    TL_iv.TL_pageListItemText tL_pageListItemText = new TL_iv.TL_pageListItemText();
                    tL_pageListItemText.text = richText2;
                    tL_pageListItemText.checkbox = ml0Var.e;
                    tL_pageListItemText.checked = ml0Var.f;
                    pageblocklist.items.add(tL_pageListItemText);
                }
            } else {
                ArrayList<TL_iv.PageBlock> arrayList5 = new ArrayList<>();
                if (!C3) {
                    TL_iv.pageBlockParagraph pageblockparagraph = new TL_iv.pageBlockParagraph();
                    pageblockparagraph.text = richText2;
                    arrayList5.add(pageblockparagraph);
                }
                arrayList5.addAll(arrayList);
                if (!arrayList5.isEmpty()) {
                    if (z) {
                        TL_iv.TL_pageListOrderedItemBlocks tL_pageListOrderedItemBlocks = new TL_iv.TL_pageListOrderedItemBlocks();
                        tL_pageListOrderedItemBlocks.num = bq1.n(i10, ".");
                        tL_pageListOrderedItemBlocks.blocks = arrayList5;
                        tL_pageListOrderedItemBlocks.checkbox = ml0Var.e;
                        tL_pageListOrderedItemBlocks.checked = ml0Var.f;
                        pageblockorderedlist.items.add(tL_pageListOrderedItemBlocks);
                    } else {
                        TL_iv.TL_pageListItemBlocks tL_pageListItemBlocks = new TL_iv.TL_pageListItemBlocks();
                        tL_pageListItemBlocks.blocks = arrayList5;
                        tL_pageListItemBlocks.checkbox = ml0Var.e;
                        tL_pageListItemBlocks.checked = ml0Var.f;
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

    public final boolean h3(defpackage.po9 r9, int r10, int r11) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.hl9.h3(po9, int, int):boolean");
    }

    public final void h4(int i) {
        View E4 = E4(i);
        if (E4 instanceof cp9) {
            ((cp9) E4).v();
        }
    }

    public final void h5(java.lang.CharSequence r19) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.hl9.h5(java.lang.CharSequence):void");
    }

    public final boolean i2() {
        vi9 editText;
        int length;
        int g;
        int A;
        Editable text;
        vl9[] vl9VarArr;
        vk9 vk9Var = this.v3;
        if (vk9Var != null && vk9Var.w() && vk9Var.p0 == vk9Var.s0) {
            if (J3()) {
                int i = vk9Var.p0;
                int i2 = vk9Var.q0;
                if (i2 == vk9Var.t0) {
                    editText = S4(i, i2);
                    if (editText != null && (g = mk9.g(vk9Var.r0, vk9Var.u0, (length = editText.length()), 0)) < (A = ow6.A(vk9Var.r0, vk9Var.u0, length, 0))) {
                        text = editText.getText();
                        if (text == null && g < A) {
                            for (vl9 vl9Var : (vl9[]) text.getSpans(g, A, vl9.class)) {
                                if (text.getSpanStart(vl9Var) >= A || text.getSpanEnd(vl9Var) <= g) {
                                }
                            }
                            return true;
                        }
                    }
                }
            } else {
                if (w3()) {
                    editText = G2(vk9Var.p0);
                } else if (u3()) {
                    editText = q2(vk9Var.p0);
                } else if (E3()) {
                    editText = m4(vk9Var.p0);
                } else {
                    cp9 K4 = K4();
                    if (K4 != null) {
                        editText = K4.getEditText();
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

    public final boolean i3() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.hl9.i3():boolean");
    }

    public final void i4(int i, int i2) {
        so9 m;
        View E4 = E4(i);
        if (E4 instanceof po9) {
            po9 po9Var = (po9) E4;
            if (i2 == 0) {
                po9Var.w();
                return;
            }
            TL_iv.pageTableCell g = po9Var.g(i2);
            if (g != null && (m = po9Var.getGrid().m(g)) != null) {
                amb.d(g, m.a.getText());
            }
        }
    }

    public final boolean j2() {
        int[] H4 = H4();
        if (H4 == null) {
            return k2(B2());
        }
        for (int i = H4[0]; i <= H4[1]; i++) {
            if (k2((ml0) this.t3.get(i))) {
                return true;
            }
        }
        return false;
    }

    public final boolean k2(ml0 ml0Var) {
        ArrayList arrayList;
        int indexOf;
        if (ml0Var != null && (indexOf = (arrayList = this.t3).indexOf(ml0Var)) >= 0 && indexOf >= 0 && indexOf < arrayList.size()) {
            ml0 ml0Var2 = (ml0) arrayList.get(indexOf);
            if (ml0Var2.c == 0) {
                TL_iv.PageBlock pageBlock = ml0Var2.b;
                if (!(pageBlock instanceof TL_iv.pageBlockParagraph) && !A3(pageBlock) && !(pageBlock instanceof TL_iv.pageBlockPreformatted) && !(pageBlock instanceof TL_iv.pageBlockFooter) && !l2(indexOf)) {
                    return false;
                }
            } else if (indexOf <= 0 || ((ml0) arrayList.get(indexOf - 1)).c < ml0Var2.c) {
                return false;
            }
            if (n3(indexOf)) {
                return true;
            }
            return false;
        }
        return false;
    }

    public final boolean k3() {
        int i = 0;
        while (true) {
            ArrayList arrayList = this.t3;
            if (i >= arrayList.size()) {
                return false;
            }
            for (n27 n27Var : P3((ml0) arrayList.get(i))) {
                if (n27Var.a()) {
                    return true;
                }
            }
            i++;
        }
    }

    public final void k4(vi9 vi9Var) {
        if (vi9Var == null) {
            return;
        }
        vi9Var.d2 = this.r3;
        vi9Var.setInlineButtonContext(this.n3);
        vi9Var.setInlineButtonClickListener(new gk9(this));
    }

    public final boolean l2(int i) {
        if (i > 0) {
            ArrayList arrayList = this.t3;
            if (i < arrayList.size() && C3(((ml0) arrayList.get(i)).b) && ((ml0) arrayList.get(i - 1)).c >= 1) {
                return true;
            }
            return false;
        }
        return false;
    }

    public final void l3() {
        for (int i = 0; i < getChildCount(); i++) {
            View childAt = getChildAt(i);
            if (childAt instanceof cp9) {
                cp9 cp9Var = (cp9) childAt;
                cp9Var.f.m();
                cp9Var.h.m();
            } else if (childAt instanceof po9) {
                po9 po9Var = (po9) childAt;
                ro9 ro9Var = po9Var.w;
                po9Var.r.m();
                for (int i2 = 0; i2 < ro9Var.getChildCount(); i2++) {
                    View childAt2 = ro9Var.getChildAt(i2);
                    if (childAt2 instanceof so9) {
                        ((so9) childAt2).a.m();
                    }
                }
            } else if (childAt instanceof bi9) {
                ((bi9) childAt).getCaptionEditText().m();
            } else if (childAt instanceof ji9) {
                ((ji9) childAt).getEditText().m();
            }
        }
    }

    public final int l4(int i) {
        Layout layout;
        View E4 = E4(i);
        if (!(E4 instanceof cp9) || (layout = ((cp9) E4).getEditText().getLayout()) == null) {
            return 0;
        }
        return layout.getText().length();
    }

    public final boolean m2() {
        int[] H4 = H4();
        if (H4 == null) {
            return n2(B2());
        }
        for (int i = H4[0]; i <= H4[1]; i++) {
            if (n2((ml0) this.t3.get(i))) {
                return true;
            }
        }
        return false;
    }

    public final void m3(boolean z) {
        vk9 vk9Var = this.v3;
        if (vk9Var != null) {
            if (z) {
                vk9Var.e(false);
            } else {
                hm.r(vk9Var.m0);
                vk9Var.t();
            }
        }
        if (z) {
            T2();
        } else {
            l3();
        }
    }

    public final vi9 m4(int i) {
        View E4 = E4(i);
        if (E4 instanceof cp9) {
            return ((cp9) E4).getAuthorEditText();
        }
        return null;
    }

    public final boolean n2(ml0 ml0Var) {
        ArrayList arrayList;
        int indexOf;
        if (ml0Var == null || (indexOf = (arrayList = this.t3).indexOf(ml0Var)) < 0 || ml0Var.c <= 0 || indexOf < 0 || indexOf >= arrayList.size() || ((ml0) arrayList.get(indexOf)).c <= 0) {
            return false;
        }
        return true;
    }

    public final boolean n3(int i) {
        if (((ml0) this.t3.get(i)).c + 1 <= ye7.t1(this.n3).m4.i0.f() - 6) {
            return true;
        }
        return false;
    }

    public final boolean o2() {
        uj9 uj9Var = this.R3;
        if (uj9Var != null) {
            if (uj9Var.e || !uj9Var.b.isEmpty()) {
                return true;
            }
            return false;
        }
        return false;
    }

    public final boolean o3(int i, boolean z, boolean z2) {
        boolean z3;
        ml0 ml0Var;
        int i2;
        int i3 = 0;
        if (i >= 0) {
            ArrayList arrayList = this.t3;
            if (i < arrayList.size()) {
                ml0 ml0Var2 = (ml0) arrayList.get(i);
                if (z) {
                    if (ml0Var2.c > 0) {
                        r2(i);
                        return true;
                    }
                } else if (ml0Var2.c == 0) {
                    TL_iv.PageBlock pageBlock = ml0Var2.b;
                    if (!(pageBlock instanceof TL_iv.pageBlockParagraph) && !A3(pageBlock) && !(pageBlock instanceof TL_iv.pageBlockPreformatted) && !(pageBlock instanceof TL_iv.pageBlockFooter)) {
                        z3 = false;
                    } else {
                        z3 = true;
                    }
                    if ((z3 || l2(i)) && n3(i)) {
                        if (i > 0) {
                            ml0Var = (ml0) arrayList.get(i - 1);
                        } else {
                            ml0Var = null;
                        }
                        if (z3) {
                            ml0Var2.c = 1;
                            if (ml0Var != null && ml0Var.d > 0) {
                                i3 = 1;
                            }
                            ml0Var2.d = i3;
                            return true;
                        }
                        ml0Var2.c = ml0Var.c;
                        if (ml0Var.d > 0) {
                            i2 = 1;
                        } else {
                            i2 = 0;
                        }
                        ml0Var2.d = i2;
                        ml0Var2.e = false;
                        ml0Var2.f = false;
                        return true;
                    }
                } else if ((z2 || (i != 0 && ((ml0) arrayList.get(i - 1)).c >= ml0Var2.c)) && n3(i)) {
                    ml0Var2.c++;
                    return true;
                }
            }
        }
        return false;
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
                int L = (hm.L(8.0f) + G.getBottom()) - (i5 - getPaddingBottom());
                if (L > 0) {
                    post(new wj9(this, L, (byte) 3));
                }
            }
        }
        this.S3 = i5;
    }

    public final void p2(ml0 ml0Var, n27 n27Var) {
        fl9 fl9Var = this.p3;
        IdentityHashMap identityHashMap = this.i4;
        IdentityHashMap identityHashMap2 = this.h4;
        if (n27Var == null) {
            for (n27 n27Var2 : P3(ml0Var)) {
                km9 km9Var = (km9) identityHashMap2.remove(n27Var2);
                if (km9Var != null) {
                    km9Var.b();
                }
                gm9 gm9Var = (gm9) identityHashMap.remove(n27Var2);
                if (gm9Var != null) {
                    gm9Var.a();
                }
            }
            ArrayList arrayList = this.t3;
            int indexOf = arrayList.indexOf(ml0Var);
            if (indexOf >= 0) {
                uj9 uj9Var = this.R3;
                if (uj9Var != null) {
                    uj9Var.d();
                }
                arrayList.remove(indexOf);
                this.g3.O(true);
                uj9 uj9Var2 = this.R3;
                if (uj9Var2 != null) {
                    uj9Var2.h();
                }
            }
            fl9Var.onContentChanged();
            return;
        }
        km9 km9Var2 = (km9) identityHashMap2.remove(n27Var);
        if (km9Var2 != null) {
            km9Var2.b();
        }
        gm9 gm9Var2 = (gm9) identityHashMap.remove(n27Var);
        if (gm9Var2 != null) {
            gm9Var2.a();
        }
        uj9 uj9Var3 = this.R3;
        if (uj9Var3 != null) {
            uj9Var3.d();
        }
        t4(ml0Var, n27Var);
        uj9 uj9Var4 = this.R3;
        if (uj9Var4 != null) {
            uj9Var4.h();
        }
        fl9Var.onContentChanged();
    }

    public final void p3(boolean z) {
        ml0 B2;
        int[] H4 = H4();
        if (H4 != null) {
            int i = H4[0];
            int i2 = H4[1];
            if (i == i2) {
                B2 = (ml0) this.t3.get(i);
            } else {
                p4(i, i2, z);
                return;
            }
        } else {
            B2 = B2();
        }
        if (B2 != null) {
            X3(B2, z);
        }
    }

    public final boolean p4(int i, int i2, boolean z) {
        boolean z2;
        if (i >= 0 && i2 >= i) {
            ArrayList arrayList = this.t3;
            if (i2 < arrayList.size()) {
                uj9 uj9Var = this.R3;
                if (uj9Var != null) {
                    uj9Var.d();
                }
                if (z) {
                    z2 = false;
                    while (i2 >= i) {
                        if (o3(i2, true, true)) {
                            z2 = true;
                        }
                        i2--;
                    }
                } else {
                    ml0 ml0Var = (ml0) arrayList.get(i);
                    if (ml0Var.c >= 1 && (i == 0 || ((ml0) arrayList.get(i - 1)).c < ml0Var.c)) {
                        return false;
                    }
                    z2 = false;
                    while (i <= i2) {
                        if (o3(i, false, true)) {
                            z2 = true;
                        }
                        i++;
                    }
                }
                if (z2) {
                    v4();
                    if (findFocus() instanceof vi9) {
                        V1();
                    } else {
                        this.g3.O(false);
                    }
                    uj9 uj9Var2 = this.R3;
                    if (uj9Var2 != null) {
                        uj9Var2.h();
                    }
                }
                return z2;
            }
        }
        return false;
    }

    public final vi9 q2(int i) {
        View E4 = E4(i);
        if (E4 instanceof bi9) {
            return ((bi9) E4).getCaptionEditText();
        }
        return null;
    }

    public final void q3(ml0 ml0Var, ArrayList arrayList, HashMap hashMap, ArrayList arrayList2) {
        ArrayList arrayList3 = ml0Var.k;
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
                ml0 ml0Var2 = new ml0(new TL_iv.pageBlockParagraph(), 0, 0);
                ml0Var2.t = longValue;
                for (int i3 = 0; i3 <= i2; i3++) {
                    ml0Var2.k.add((Long) arrayList3.get(i3));
                }
                int i4 = go9.b;
                ebc K = ebc.K(go9.class);
                K.H = ml0Var2;
                K.I = this.n4;
                arrayList2.add(K);
                this.x4.add(ml0Var2);
            }
        }
    }

    public final void q4(ml0 ml0Var) {
        View E1 = E1(ml0Var);
        if (E1 instanceof em9) {
            em9 em9Var = (em9) E1;
            ArrayList arrayList = em9Var.E;
            if (em9Var.a != null) {
                em9Var.p();
                if (em9Var.a0 >= arrayList.size()) {
                    em9Var.a0 = Math.max(0, arrayList.size() - 1);
                }
                em9Var.q(false);
                em9Var.requestLayout();
                em9Var.invalidate();
            }
        }
    }

    public final void r2(int i) {
        ml0 ml0Var;
        int i2;
        ArrayList arrayList = this.t3;
        ml0 ml0Var2 = (ml0) arrayList.get(i);
        int i3 = ml0Var2.c;
        if (i3 > 0) {
            int i4 = i3 - 1;
            ml0Var2.c = i4;
            if (i4 == 0) {
                ml0Var2.d = 0;
                ml0Var2.e = false;
                ml0Var2.f = false;
            }
            while (true) {
                i++;
                if (i < arrayList.size() && (i2 = (ml0Var = (ml0) arrayList.get(i)).c) > i3) {
                    ml0Var.c = i2 - 1;
                } else {
                    return;
                }
            }
        }
    }

    public final void r3() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.hl9.r3():void");
    }

    public final void r4() {
        post(new p82(this, (byte) 3));
    }

    public final cp9 s2(int i) {
        if (i < 0) {
            return null;
        }
        View m = this.f3.m(i);
        if (!(m instanceof cp9)) {
            return null;
        }
        return (cp9) m;
    }

    public final void s3(defpackage.ml0 r12) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.hl9.s3(ml0):void");
    }

    public final void s4(int i) {
        ArrayList arrayList = this.t3;
        int min = Math.min(arrayList.size() - 1, i + 1);
        for (int max = Math.max(0, i - 1); max <= min; max++) {
            ml0 ml0Var = (ml0) arrayList.get(max);
            if (ml0Var.c > 0) {
                View E1 = E1(ml0Var);
                if (E1 instanceof cp9) {
                    ((cp9) E1).F();
                }
            }
        }
    }

    public void setAdaptiveLinkDialogs(boolean z) {
        this.r3 = z;
    }

    public void setAllowTapAboveContent(boolean z) {
        this.Z3 = z;
    }

    public void setFileRefParentObject(s67 s67Var) {
        this.q3 = s67Var;
    }

    public void setInitialText(CharSequence charSequence) {
        if (charSequence == null) {
            return;
        }
        this.V3 = new ArrayList();
        ArrayList arrayList = this.t3;
        U2(arrayList, mm9.b(charSequence), this.u3);
        for (int size = arrayList.size(); size < arrayList.size(); size++) {
            this.V3.add((ml0) arrayList.get(size));
        }
        this.g3.O(false);
    }

    public final void t2() {
        E2();
        this.s3 = null;
        this.j4 = null;
        this.k4 = null;
        this.R3 = new uj9(this.w4);
        D4();
        this.R3.j();
        fl9 fl9Var = this.p3;
        if (fl9Var != null) {
            fl9Var.N();
        }
    }

    public final void t4(ml0 ml0Var, n27 n27Var) {
        int i;
        if (ml0Var == null) {
            return;
        }
        if (z3(ml0Var.b)) {
            ArrayList e3 = e3(ml0Var.b);
            ArrayList arrayList = ml0Var.h;
            if (arrayList != null) {
                i = arrayList.indexOf(n27Var);
            } else {
                i = -1;
            }
            if (i >= 0) {
                ml0Var.h.remove(i);
                if (e3 != null && i < e3.size()) {
                    e3.remove(i);
                }
            }
            if (ml0Var.h.isEmpty()) {
                u4(ml0Var);
                return;
            }
            int size = ml0Var.h.size();
            ncc nccVar = this.g3;
            if (size == 1) {
                TL_iv.PageCaption pageCaption = ml0Var.b.caption;
                TL_iv.PageBlock pageBlock = (TL_iv.PageBlock) e3.get(0);
                ml0Var.b = pageBlock;
                pageBlock.caption = pageCaption;
                ml0Var.g = (n27) ml0Var.h.get(0);
                ml0Var.h = null;
                nccVar.O(true);
                q4(ml0Var);
                return;
            }
            nccVar.O(true);
            q4(ml0Var);
            return;
        }
        u4(ml0Var);
    }

    public final boolean u3() {
        int i;
        vk9 vk9Var = this.v3;
        if (vk9Var != null && vk9Var.w() && (i = vk9Var.p0) == vk9Var.s0 && i >= 0 && i < this.x4.size()) {
            return E4(i) instanceof bi9;
        }
        return false;
    }

    public final void u4(ml0 ml0Var) {
        ArrayList arrayList = this.t3;
        int indexOf = arrayList.indexOf(ml0Var);
        if (indexOf >= 0) {
            arrayList.remove(indexOf);
            this.g3.O(true);
        }
    }

    public final boolean v2() {
        ArrayList arrayList;
        HashMap hashMap = new HashMap();
        int i = 0;
        while (true) {
            arrayList = this.t3;
            if (i >= arrayList.size()) {
                break;
            }
            ml0 ml0Var = (ml0) arrayList.get(i);
            boolean z = ml0Var.i;
            ArrayList arrayList2 = ml0Var.k;
            if (!z) {
                for (int i2 = 0; i2 < arrayList2.size(); i2++) {
                    Map.EL.merge(hashMap, (Long) arrayList2.get(i2), 1, new y01((byte) 1));
                }
            }
            i++;
        }
        boolean z2 = false;
        for (int i3 = 0; i3 < arrayList.size(); i3++) {
            ml0 ml0Var2 = (ml0) arrayList.get(i3);
            ArrayList arrayList3 = ml0Var2.k;
            if (arrayList3.size() == 1 && (ml0Var2.b instanceof TL_iv.pageBlockParagraph)) {
                Long l = (Long) arrayList3.get(0);
                l.getClass();
                Integer num = (Integer) hashMap.get(l);
                if (num != null && num.intValue() == 1) {
                    TL_iv.pageBlockBlockquote pageblockblockquote = new TL_iv.pageBlockBlockquote();
                    TL_iv.RichText richText = ml0Var2.b.text;
                    if (richText == null) {
                        richText = new TL_iv.textEmpty();
                    }
                    pageblockblockquote.text = richText;
                    TL_iv.RichText richText2 = (TL_iv.RichText) this.u3.remove(l);
                    if (richText2 == null) {
                        richText2 = new TL_iv.textEmpty();
                    }
                    pageblockblockquote.caption = richText2;
                    ml0Var2.b = pageblockblockquote;
                    arrayList3.clear();
                    z2 = true;
                }
            }
        }
        return z2;
    }

    public final void v4() {
        int i = 0;
        while (true) {
            ArrayList arrayList = this.t3;
            if (i < arrayList.size()) {
                ml0 ml0Var = (ml0) arrayList.get(i);
                if (ml0Var.c > 0 && ml0Var.d > 0 && !C3(ml0Var.b)) {
                    int i2 = ml0Var.c;
                    int i3 = 1;
                    for (int i4 = i - 1; i4 >= 0; i4--) {
                        ml0 ml0Var2 = (ml0) arrayList.get(i4);
                        int i5 = ml0Var2.c;
                        if (i5 < i2) {
                            break;
                        }
                        if (i5 == i2 && !C3(ml0Var2.b)) {
                            if (ml0Var2.d <= 0) {
                                break;
                            }
                            i3++;
                        }
                    }
                    ml0Var.d = i3;
                }
                i++;
            } else {
                return;
            }
        }
    }

    public final ArrayList w2() {
        TLRPC.Document document;
        n27 n27Var;
        TLRPC.Document document2;
        ArrayList arrayList = new ArrayList();
        HashSet hashSet = new HashSet();
        int i = 0;
        while (true) {
            ArrayList arrayList2 = this.t3;
            if (i < arrayList2.size()) {
                ml0 ml0Var = (ml0) arrayList2.get(i);
                if ((ml0Var.b instanceof TL_iv.pageBlockDocument) && (n27Var = ml0Var.g) != null && n27Var.b() && (document2 = ml0Var.g.h) != null) {
                    ((TL_iv.pageBlockDocument) ml0Var.b).document_id = document2.id;
                }
                for (n27 n27Var2 : P3(ml0Var)) {
                    if (n27Var2.b() && (document = n27Var2.h) != null) {
                        long j = document.id;
                        if (j != 0 && document.access_hash != 0 && hashSet.add(Long.valueOf(j))) {
                            arrayList.add(n27Var2.h);
                        }
                    }
                }
                i++;
            } else {
                return arrayList;
            }
        }
    }

    public final boolean w3() {
        int i;
        vk9 vk9Var = this.v3;
        if (vk9Var != null && vk9Var.w() && (i = vk9Var.p0) == vk9Var.s0 && v3(C4(i))) {
            return true;
        }
        return false;
    }

    public final void w4(String str) {
        vk9 vk9Var = this.v3;
        U1(vk9Var.p0, vk9Var.r0, vk9Var.s0, vk9Var.u0, str.split("\n", -1));
    }

    public final ArrayList x2(int i, int i2) {
        TLRPC.Document document;
        ArrayList arrayList = new ArrayList();
        HashSet hashSet = new HashSet();
        while (i <= i2) {
            ArrayList arrayList2 = this.t3;
            if (i >= arrayList2.size()) {
                break;
            }
            for (n27 n27Var : P3((ml0) arrayList2.get(i))) {
                if (n27Var.b() && (document = n27Var.h) != null && hashSet.add(Long.valueOf(document.id))) {
                    arrayList.add(n27Var.h);
                }
            }
            i++;
        }
        return arrayList;
    }

    public final n27 x4(TL_iv.PageBlock pageBlock) {
        TLRPC.Photo photo;
        ArrayList<TLRPC.Photo> arrayList;
        if (pageBlock instanceof TL_iv.pageBlockAudio) {
            TLRPC.Document Q2 = Q2(((TL_iv.pageBlockAudio) pageBlock).audio_id);
            if (Q2 != null) {
                n27 n27Var = new n27();
                n27Var.c = true;
                n27Var.a = (byte) 2;
                n27Var.h = Q2;
                n27Var.i = Q2;
                return n27Var;
            }
        } else if (pageBlock instanceof TL_iv.pageBlockDocument) {
            TLRPC.Document Q22 = Q2(((TL_iv.pageBlockDocument) pageBlock).document_id);
            if (Q22 != null) {
                n27 n27Var2 = new n27();
                n27Var2.d = true;
                n27Var2.a = (byte) 2;
                n27Var2.h = Q22;
                return n27Var2;
            }
        } else {
            if (pageBlock instanceof TL_iv.pageBlockVideo) {
                TL_iv.pageBlockVideo pageblockvideo = (TL_iv.pageBlockVideo) pageBlock;
                TLRPC.Document Q23 = Q2(pageblockvideo.video_id);
                if (Q23 != null) {
                    n27 n27Var3 = new n27();
                    n27Var3.b = true;
                    n27Var3.a = (byte) 2;
                    n27Var3.h = Q23;
                    n27Var3.n = pageblockvideo.spoiler;
                    for (int i = 0; i < Q23.attributes.size(); i++) {
                        if (Q23.attributes.get(i) instanceof TLRPC.TL_documentAttributeVideo) {
                            TLRPC.TL_documentAttributeVideo tL_documentAttributeVideo = (TLRPC.TL_documentAttributeVideo) Q23.attributes.get(i);
                            n27Var3.j = tL_documentAttributeVideo.w;
                            n27Var3.k = tL_documentAttributeVideo.h;
                            return n27Var3;
                        }
                    }
                    return n27Var3;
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
                            for (n27 n27Var4 : P3((ml0) this.t3.get(i3))) {
                                if (n27Var4 != null && (photo = n27Var4.g) != null && photo.id == j) {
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
                            HashMap hashMap = fm9.a;
                            synchronized (fm9.class) {
                                if (i2 == 0) {
                                    photo = null;
                                } else {
                                    photo = (TLRPC.Photo) fm9.a.get(Long.valueOf(j));
                                }
                            }
                        }
                    }
                }
                if (photo != null) {
                    n27 n27Var5 = new n27();
                    n27Var5.a = (byte) 2;
                    n27Var5.g = photo;
                    n27Var5.n = pageblockphoto.spoiler;
                    TLRPC.PhotoSize w = ad4.w(photo.sizes, hm.Y0(false), false, null, false);
                    if (w != null) {
                        n27Var5.j = w.w;
                        n27Var5.k = w.h;
                    }
                    return n27Var5;
                }
            }
        }
        return null;
    }

    public final ArrayList y2(int i, int i2) {
        TLRPC.Photo photo;
        ArrayList arrayList = new ArrayList();
        HashSet hashSet = new HashSet();
        while (i <= i2) {
            ArrayList arrayList2 = this.t3;
            if (i >= arrayList2.size()) {
                break;
            }
            for (n27 n27Var : P3((ml0) arrayList2.get(i))) {
                if (n27Var.b() && (photo = n27Var.g) != null && hashSet.add(Long.valueOf(photo.id))) {
                    arrayList.add(n27Var.g);
                }
            }
            i++;
        }
        return arrayList;
    }

    public final void y4(ml0 ml0Var) {
        TL_iv.PageBlock pageBlock;
        if (this.s3 != null && ml0Var != null && (pageBlock = ml0Var.b) != null) {
            boolean z3 = z3(pageBlock);
            TL_iv.PageBlock pageBlock2 = ml0Var.b;
            if (z3) {
                ArrayList e3 = e3(pageBlock2);
                ml0Var.h = new ArrayList();
                if (e3 != null) {
                    for (int i = 0; i < e3.size(); i++) {
                        n27 x4 = x4((TL_iv.PageBlock) e3.get(i));
                        ArrayList arrayList = ml0Var.h;
                        if (x4 == null) {
                            x4 = new n27();
                        }
                        arrayList.add(x4);
                    }
                    return;
                }
                return;
            }
            n27 x42 = x4(pageBlock2);
            if (x42 != null) {
                ml0Var.g = x42;
            }
        }
    }

    public final ArrayList z2() {
        TLRPC.Photo photo;
        ArrayList arrayList = new ArrayList();
        HashSet hashSet = new HashSet();
        int i = 0;
        while (true) {
            ArrayList arrayList2 = this.t3;
            if (i < arrayList2.size()) {
                for (n27 n27Var : P3((ml0) arrayList2.get(i))) {
                    if (n27Var.b() && (photo = n27Var.g) != null && hashSet.add(Long.valueOf(photo.id))) {
                        arrayList.add(n27Var.g);
                    }
                }
                i++;
            } else {
                return arrayList;
            }
        }
    }

    public final ArrayList z4(ArrayList arrayList) {
        ArrayList arrayList2 = new ArrayList(arrayList.size());
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            ml0 ml0Var = (ml0) obj;
            boolean z3 = z3(ml0Var.b);
            TL_iv.PageBlock pageBlock = ml0Var.b;
            if (z3) {
                ArrayList e3 = e3(pageBlock);
                ArrayList arrayList3 = new ArrayList();
                ArrayList arrayList4 = new ArrayList();
                if (e3 != null) {
                    int size2 = e3.size();
                    int i2 = 0;
                    while (i2 < size2) {
                        Object obj2 = e3.get(i2);
                        i2++;
                        TL_iv.PageBlock pageBlock2 = (TL_iv.PageBlock) obj2;
                        n27 x4 = x4(pageBlock2);
                        if (x4 != null) {
                            arrayList3.add(pageBlock2);
                            arrayList4.add(x4);
                        }
                    }
                    e3.clear();
                    e3.addAll(arrayList3);
                }
                if (!arrayList4.isEmpty()) {
                    ml0Var.h = arrayList4;
                    arrayList2.add(ml0Var);
                }
            } else if (!(pageBlock instanceof TL_iv.pageBlockPhoto) && !(pageBlock instanceof TL_iv.pageBlockVideo) && !(pageBlock instanceof TL_iv.pageBlockAudio) && !(pageBlock instanceof TL_iv.pageBlockDocument)) {
                arrayList2.add(ml0Var);
            } else {
                n27 x42 = x4(pageBlock);
                if (x42 != null) {
                    ml0Var.g = x42;
                    arrayList2.add(ml0Var);
                }
            }
        }
        return arrayList2;
    }
}
