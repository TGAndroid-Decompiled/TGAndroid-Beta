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
public final class mq9 extends t4f {
    public static final ArrayList D4 = new ArrayList();
    public int A3;
    public final ArrayList A4;
    public int B3;
    public ij9 B4;
    public int C3;
    public int C4;
    public boolean D3;
    public float E3;
    public float F3;
    public float G3;
    public float H3;
    public View I3;
    public b92 J3;
    public boolean K3;
    public boolean L3;
    public boolean M3;
    public boolean N3;
    public qhc O3;
    public qhc P3;
    public long Q3;
    public float R3;
    public float S3;
    public boolean T3;
    public bp9 U3;
    public int V3;
    public do9 W3;
    public final d92 X3;
    public ArrayList Y3;
    public int Z3;
    public int a4;
    public int b4;
    public boolean c4;
    public nm0 d4;
    public boolean e4;
    public final eq9 f4;
    public final mp9 g4;
    public final fq9 h4;
    public final gq9 i4;
    public final hq9 j4;
    public final IdentityHashMap k4;
    public final IdentityHashMap l4;
    public nm0 m4;
    public nm0 n4;
    public final iq9 o4;
    public final sp9 p4;
    public final int q3;
    public final tp9 q4;
    public final wie r3;
    public final up9 r4;
    public final kq9 s3;
    public final vp9 s4;
    public xa7 t3;
    public ut9 t4;
    public boolean u3;
    public g16 u4;
    public ylc v3;
    public int v4;
    public final ArrayList w3;
    public int w4;
    public final HashMap x3;
    public final np9 x4;
    public final aq9 y3;
    public final wp9 y4;
    public final nhe z3;
    public final ph8 z4;

    public mq9(Context context, int i, wie wieVar, kq9 kq9Var) {
        super(context, i, 0, false, new xq8(r1, (byte) 14), new tb9(r1, (byte) 7), null, wieVar);
        this.u3 = true;
        this.w3 = new ArrayList();
        this.x3 = new HashMap();
        this.A3 = -1;
        this.B3 = -1;
        this.C3 = 0;
        this.X3 = new d92(this, (byte) 3);
        this.c4 = true;
        this.f4 = new eq9(this);
        this.g4 = new mp9(this);
        this.h4 = new fq9(this);
        this.i4 = new gq9(this);
        this.j4 = new hq9(this);
        this.k4 = new IdentityHashMap();
        this.l4 = new IdentityHashMap();
        this.o4 = new iq9(this);
        this.p4 = new sp9(this);
        this.q4 = new tp9(this);
        this.r4 = new up9(this);
        this.s4 = new vp9(this);
        this.v4 = -1;
        this.w4 = -1;
        this.x4 = new np9(this);
        this.y4 = new wp9(this);
        ph8 ph8Var = new ph8(this, (byte) 10);
        this.z4 = ph8Var;
        this.A4 = new ArrayList();
        this.C4 = -1;
        mq9[] mq9VarArr = {this};
        this.q3 = i;
        this.r3 = wieVar;
        this.s3 = kq9Var;
        this.j3.r = false;
        setClipToPadding(false);
        setClipChildren(false);
        N1(new xq8(this, (byte) 15), false);
        setReorderLongPressEnabled(false);
        I1(true);
        aq9 aq9Var = new aq9(this, kq9Var);
        this.y3 = aq9Var;
        aq9Var.Q(this);
        aq9Var.z0 = this.i3;
        nhe m = aq9Var.m(context);
        this.z3 = m;
        nm.F2(m);
        aq9Var.D = new cq9(this, kq9Var);
        l(new rk1(this, kq9Var, (byte) 12));
        this.U3 = new bp9(ph8Var);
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

    public static boolean C3(nm0 nm0Var) {
        if (nm0Var != null && (nm0Var.b instanceof TL_iv.pageBlockDetails)) {
            return true;
        }
        return false;
    }

    public static boolean E3(TL_iv.PageBlock pageBlock) {
        if ((pageBlock instanceof TL_iv.pageBlockBlockquote) || (pageBlock instanceof TL_iv.pageBlockBlockquoteBlocks) || (pageBlock instanceof TL_iv.pageBlockPullquote) || J3(pageBlock) || (pageBlock instanceof TL_iv.pageBlockDetails) || !hu9.y(pageBlock).isEmpty()) {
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

    public static boolean K3(nm0 nm0Var) {
        if (nm0Var != null && !nm0Var.i && !C3(nm0Var) && (nm0Var.b instanceof TL_iv.pageBlockParagraph) && nm0Var.c == 0 && nm0Var.d == 0 && !nm0Var.e && nm0Var.k.isEmpty()) {
            return true;
        }
        return false;
    }

    public static void O2(nm0 nm0Var, ArrayList arrayList) {
        int i;
        int i2;
        TLRPC.Document document;
        TL_iv.pageBlockCollage pageblockcollage;
        long j;
        TL_iv.PageBlock pageBlock = nm0Var.b;
        if (pageBlock instanceof TL_iv.pageBlockDivider) {
            arrayList.add(pageBlock);
        } else if (pageBlock instanceof TL_iv.pageBlockPhoto) {
            v67 v67Var = nm0Var.g;
            if (v67Var != null && v67Var.b()) {
                TL_iv.PageBlock pageBlock2 = nm0Var.b;
                if (((TL_iv.pageBlockPhoto) pageBlock2).photo_id != 0) {
                    if (pageBlock2.caption == null) {
                        pageBlock2.caption = new TLObject();
                        nm0Var.b.caption.text = new TL_iv.textEmpty();
                        nm0Var.b.caption.credit = new TL_iv.textEmpty();
                    }
                    arrayList.add(nm0Var.b);
                }
            }
        } else if (pageBlock instanceof TL_iv.pageBlockVideo) {
            v67 v67Var2 = nm0Var.g;
            if (v67Var2 != null && v67Var2.b()) {
                TL_iv.PageBlock pageBlock3 = nm0Var.b;
                if (((TL_iv.pageBlockVideo) pageBlock3).video_id != 0) {
                    if (pageBlock3.caption == null) {
                        pageBlock3.caption = new TLObject();
                        nm0Var.b.caption.text = new TL_iv.textEmpty();
                        nm0Var.b.caption.credit = new TL_iv.textEmpty();
                    }
                    arrayList.add(nm0Var.b);
                }
            }
        } else {
            boolean G3 = G3(pageBlock);
            TL_iv.PageBlock pageBlock4 = nm0Var.b;
            if (G3) {
                ArrayList l3 = l3(pageBlock4);
                List W3 = W3(nm0Var);
                ArrayList<TL_iv.PageBlock> arrayList2 = new ArrayList<>();
                for (int i3 = 0; l3 != null && i3 < l3.size() && i3 < W3.size(); i3++) {
                    TL_iv.PageBlock pageBlock5 = (TL_iv.PageBlock) l3.get(i3);
                    if (((v67) W3.get(i3)).b()) {
                        if (pageBlock5 instanceof TL_iv.pageBlockPhoto) {
                            j = ((TL_iv.pageBlockPhoto) pageBlock5).photo_id;
                        } else if (pageBlock5 instanceof TL_iv.pageBlockVideo) {
                            j = ((TL_iv.pageBlockVideo) pageBlock5).video_id;
                        } else {
                            j = 0;
                        }
                        if (j != 0) {
                            jn9.d(pageBlock5);
                            arrayList2.add(pageBlock5);
                        }
                    }
                }
                if (arrayList2.size() >= 2) {
                    if (nm0Var.b instanceof TL_iv.pageBlockSlideshow) {
                        TL_iv.pageBlockSlideshow pageblockslideshow = new TL_iv.pageBlockSlideshow();
                        pageblockslideshow.items = arrayList2;
                        pageblockslideshow.caption = nm0Var.b.caption;
                        pageblockcollage = pageblockslideshow;
                    } else {
                        TL_iv.pageBlockCollage pageblockcollage2 = new TL_iv.pageBlockCollage();
                        pageblockcollage2.items = arrayList2;
                        pageblockcollage2.caption = nm0Var.b.caption;
                        pageblockcollage = pageblockcollage2;
                    }
                    jn9.d(pageblockcollage);
                    arrayList.add(pageblockcollage);
                } else if (arrayList2.size() == 1) {
                    arrayList.add(arrayList2.get(0));
                }
            } else if (pageBlock4 instanceof TL_iv.pageBlockAudio) {
                v67 v67Var3 = nm0Var.g;
                if (v67Var3 != null && v67Var3.b()) {
                    TL_iv.PageBlock pageBlock6 = nm0Var.b;
                    if (((TL_iv.pageBlockAudio) pageBlock6).audio_id != 0) {
                        if (pageBlock6.caption == null) {
                            pageBlock6.caption = new TLObject();
                            nm0Var.b.caption.text = new TL_iv.textEmpty();
                            nm0Var.b.caption.credit = new TL_iv.textEmpty();
                        }
                        arrayList.add(nm0Var.b);
                    }
                }
            } else if (pageBlock4 instanceof TL_iv.pageBlockDocument) {
                v67 v67Var4 = nm0Var.g;
                if (v67Var4 != null && (document = v67Var4.h) != null) {
                    ((TL_iv.pageBlockDocument) pageBlock4).document_id = document.id;
                }
                if (v67Var4 != null && v67Var4.b()) {
                    TL_iv.PageBlock pageBlock7 = nm0Var.b;
                    if (((TL_iv.pageBlockDocument) pageBlock7).document_id != 0) {
                        jn9.d(pageBlock7);
                        arrayList.add(nm0Var.b);
                    }
                }
            } else if (pageBlock4 instanceof TL_iv.pageBlockMap) {
                TL_iv.pageBlockMap pageblockmap = (TL_iv.pageBlockMap) pageBlock4;
                int i4 = dr9.Q;
                if (pageblockmap.geo instanceof u0c) {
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
                    arrayList.add(nm0Var.b);
                }
            } else if (pageBlock4 instanceof TL_iv.pageBlockTable) {
                TL_iv.pageBlockTable pageblocktable = (TL_iv.pageBlockTable) pageBlock4;
                if (pageblocktable.title == null) {
                    pageblocktable.title = new TL_iv.textEmpty();
                }
                if (pageblocktable.rows != null) {
                    for (int i5 = 0; i5 < pageblocktable.rows.size(); i5++) {
                        rhc rhcVar = pageblocktable.rows.get(i5);
                        if (rhcVar.cells != null) {
                            for (int i6 = 0; i6 < rhcVar.cells.size(); i6++) {
                                qhc qhcVar = rhcVar.cells.get(i6);
                                if (qhcVar.text == null) {
                                    hee.c(qhcVar, "");
                                } else {
                                    qhcVar.flags |= 128;
                                }
                                int i7 = qhcVar.colspan;
                                int i8 = qhcVar.flags;
                                if (i7 > 1) {
                                    i = i8 | 2;
                                } else {
                                    i = i8 & (-3);
                                }
                                qhcVar.flags = i;
                                if (qhcVar.rowspan > 1) {
                                    i2 = i | 4;
                                } else {
                                    i2 = i & (-5);
                                }
                                qhcVar.flags = i2;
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
                            nm0 nm0Var = new nm0(pageBlock, i, i2);
                            nm0Var.e = z2;
                            nm0Var.f = z3;
                            arrayList.add(nm0Var);
                        }
                        z4 = true;
                    } else {
                        arrayList.add(new nm0(pageBlock, i, z ? 1 : 0));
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

    public static TL_iv.PageBlock S3(nm0 nm0Var, v67 v67Var) {
        int i;
        boolean G3 = G3(nm0Var.b);
        TL_iv.PageBlock pageBlock = nm0Var.b;
        if (G3) {
            ArrayList l3 = l3(pageBlock);
            ArrayList arrayList = nm0Var.h;
            if (arrayList != null) {
                i = arrayList.indexOf(v67Var);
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
            ArrayList<mhc> arrayList2 = ((TL_iv.pageBlockOrderedList) pageBlock).items;
            int size = arrayList2.size();
            int i3 = 1;
            while (i2 < size) {
                mhc mhcVar = arrayList2.get(i2);
                i2++;
                mhc mhcVar2 = mhcVar;
                if (mhcVar2 instanceof ohc) {
                    X1(arrayList, ((ohc) mhcVar2).text, i, i3, mhcVar2.checkbox, mhcVar2.checked);
                } else if (mhcVar2 instanceof nhc) {
                    int i4 = i3;
                    S2(arrayList, ((nhc) mhcVar2).blocks, i, true, i4, mhcVar2.checkbox, mhcVar2.checked);
                    i3 = i4;
                }
                i3++;
            }
            return;
        }
        ArrayList<hhc> arrayList3 = ((TL_iv.pageBlockList) pageBlock).items;
        int size2 = arrayList3.size();
        while (i2 < size2) {
            hhc hhcVar = arrayList3.get(i2);
            i2++;
            hhc hhcVar2 = hhcVar;
            if (hhcVar2 instanceof khc) {
                X1(arrayList, ((khc) hhcVar2).text, i, 0, hhcVar2.checkbox, hhcVar2.checked);
            } else if (hhcVar2 instanceof ihc) {
                S2(arrayList, ((ihc) hhcVar2).blocks, i, false, 0, hhcVar2.checkbox, hhcVar2.checked);
            }
        }
    }

    public static void T3(defpackage.mq9[] r20, java.util.ArrayList r21, defpackage.o4f r22) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.mq9.T3(mq9[], java.util.ArrayList, o4f):void");
    }

    public static List W3(nm0 nm0Var) {
        if (nm0Var == null) {
            return Collections.EMPTY_LIST;
        }
        if (G3(nm0Var.b)) {
            ArrayList arrayList = nm0Var.h;
            if (arrayList != null) {
                return arrayList;
            }
            return Collections.EMPTY_LIST;
        }
        v67 v67Var = nm0Var.g;
        if (v67Var != null) {
            return Collections.singletonList(v67Var);
        }
        return Collections.EMPTY_LIST;
    }

    public static void X1(ArrayList arrayList, TL_iv.RichText richText, int i, int i2, boolean z, boolean z2) {
        TL_iv.pageBlockParagraph pageblockparagraph = new TL_iv.pageBlockParagraph();
        if (richText == null) {
            richText = new TL_iv.textEmpty();
        }
        pageblockparagraph.text = richText;
        nm0 nm0Var = new nm0(pageblockparagraph, i, i2);
        nm0Var.e = z;
        nm0Var.f = z2;
        arrayList.add(nm0Var);
    }

    public static do9 X3(View view) {
        if (view instanceof hu9) {
            return ((hu9) view).getEditText();
        }
        if (view instanceof kn9) {
            return ((kn9) view).getCaptionEditText();
        }
        if (view instanceof rn9) {
            return ((rn9) view).getEditText();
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

    public static ut9 Z2(do9 do9Var) {
        for (ViewParent parent = do9Var.getParent(); parent != null; parent = parent.getParent()) {
            if (parent instanceof ut9) {
                return (ut9) parent;
            }
        }
        return null;
    }

    public static v67 Z3(uu6 uu6Var, String str) {
        boolean z;
        int i;
        v67 v67Var = new v67();
        v67Var.b = uu6Var.b;
        v67Var.e = str;
        v67Var.j = uu6Var.F;
        v67Var.k = uu6Var.G;
        String str2 = uu6Var.h;
        int i2 = 0;
        if (str2 != null && str != null && str.equals(str2)) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            i = 0;
        } else {
            i = uu6Var.J;
        }
        v67Var.l = i;
        if (!z) {
            i2 = uu6Var.K;
        }
        v67Var.m = i2;
        v67Var.a = (byte) 1;
        v67Var.f = 0.0f;
        return v67Var;
    }

    public static boolean a5(TL_iv.pageBlockTable pageblocktable) {
        TL_iv.RichText richText = pageblocktable.title;
        if (richText != null && !TextUtils.isEmpty(ju9.l(richText))) {
            return true;
        }
        if (pageblocktable.rows == null) {
            return false;
        }
        for (int i = 0; i < pageblocktable.rows.size(); i++) {
            rhc rhcVar = pageblocktable.rows.get(i);
            for (int i2 = 0; i2 < rhcVar.cells.size(); i2++) {
                if (!hee.g(rhcVar.cells.get(i2)).isEmpty()) {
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
                        arrayList.add(new nm0(pageblockdetails, 0, 0));
                        int size2 = arrayList.size();
                        b3(arrayList, pageblockdetails.blocks, map);
                        if (arrayList.size() == size2) {
                            arrayList.add(new nm0(new TL_iv.pageBlockParagraph(), 0, 0));
                        }
                        nm0 nm0Var = new nm0(new TL_iv.pageBlockParagraph(), 0, 0);
                        nm0Var.i = true;
                        arrayList.add(nm0Var);
                    } else if (pageBlock instanceof TL_iv.pageBlockBlockquoteBlocks) {
                        TL_iv.pageBlockBlockquoteBlocks pageblockblockquoteblocks = (TL_iv.pageBlockBlockquoteBlocks) pageBlock;
                        long a = nn9.a();
                        b3(arrayList, pageblockblockquoteblocks.blocks, map);
                        for (int size3 = arrayList.size(); size3 < arrayList.size(); size3++) {
                            ((nm0) arrayList.get(size3)).k.add(0, Long.valueOf(a));
                        }
                        if (map != null && (richText = pageblockblockquoteblocks.caption) != null && !(richText instanceof TL_iv.textEmpty)) {
                            map.put(Long.valueOf(a), pageblockblockquoteblocks.caption);
                        }
                    } else {
                        arrayList.add(new nm0(pageBlock, 0, 0));
                    }
                } else {
                    T2(arrayList, pageBlock, 1);
                }
            }
        }
    }

    public static FrameLayout b5(ut9 ut9Var, boolean z) {
        int i;
        xt9 m;
        hee model = ut9Var.getModel();
        if (model != null) {
            int i2 = Integer.MAX_VALUE;
            if (z) {
                i = -1;
            } else {
                i = Integer.MAX_VALUE;
            }
            qhc qhcVar = null;
            for (qhc qhcVar2 : ut9Var.getSelectedCells()) {
                int a = model.a(qhcVar2);
                int o = z ? (hee.o(qhcVar2) + model.b(qhcVar2)) - 1 : model.b(qhcVar2);
                if (!z ? o < i || (o == i && a < i2) : o > i || (o == i && a < i2)) {
                    qhcVar = qhcVar2;
                    i2 = a;
                    i = o;
                }
            }
            if (qhcVar != null && (m = ut9Var.getGrid().m(qhcVar)) != null) {
                return m;
            }
        }
        return ut9Var;
    }

    public static ArrayList c3(ylc ylcVar, HashMap hashMap) {
        ArrayList arrayList = new ArrayList();
        b3(arrayList, ylcVar.blocks, hashMap);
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

    public static int[] n5(ut9 ut9Var) {
        int i;
        int i2;
        hee heeVar = ut9Var.J;
        if (heeVar != null) {
            i = heeVar.g.size();
        } else {
            i = 0;
        }
        while (i >= 0) {
            do9 m = ut9Var.m(i);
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

    public static boolean q4(do9 do9Var, float f, float f2) {
        int[] iArr;
        if (do9Var != null && do9Var.getVisibility() == 0) {
            do9Var.getLocationOnScreen(new int[2]);
            float f3 = f - iArr[0];
            float f4 = f2 - iArr[1];
            if (f3 >= 0.0f && f4 >= 0.0f && f3 <= do9Var.getWidth() && f4 <= do9Var.getHeight()) {
                int offsetForPosition = do9Var.getOffsetForPosition(f3, f4);
                if (offsetForPosition < 0) {
                    offsetForPosition = 0;
                }
                do9Var.Q();
                do9Var.setSelection(Math.max(0, Math.min(offsetForPosition, do9Var.length())));
                return true;
            }
        }
        return false;
    }

    public void setEditTextsLocked(boolean z) {
        for (int i = 0; i < getChildCount(); i++) {
            View childAt = getChildAt(i);
            if (childAt instanceof hu9) {
                ((hu9) childAt).setLocked(z);
            } else if (childAt instanceof ut9) {
                ((ut9) childAt).setLocked(z);
            } else if (childAt instanceof kn9) {
                ((kn9) childAt).getCaptionEditText().setLocked(z);
            } else if (childAt instanceof rn9) {
                ((rn9) childAt).setLocked(z);
            } else if (childAt instanceof vn9) {
                childAt.invalidate();
            }
        }
    }

    public static int u4(int i, nm0 nm0Var, boolean z) {
        int i2;
        if (nm0Var == null) {
            return nm.M(2.0f);
        }
        if (z) {
            i2 = nm0Var.l;
        } else {
            i2 = nm0Var.m;
        }
        int size = nm0Var.k.size() - i2;
        return g59.x(16.0f, Math.max(0, i - size), nm.M(2.0f));
    }

    public static int v4(nm0 nm0Var, nm0 nm0Var2) {
        ArrayList arrayList = nm0Var.k;
        int i = 0;
        if (nm0Var2 == null) {
            return 0;
        }
        ArrayList arrayList2 = nm0Var2.k;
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
        this.U3 = new bp9(this.z4);
        K4();
        this.U3.j();
        kq9 kq9Var = this.s3;
        if (kq9Var != null) {
            kq9Var.e0();
        }
    }

    public final void A4(nm0 nm0Var, v67 v67Var) {
        int i;
        if (nm0Var == null) {
            return;
        }
        if (G3(nm0Var.b)) {
            ArrayList l3 = l3(nm0Var.b);
            ArrayList arrayList = nm0Var.h;
            if (arrayList != null) {
                i = arrayList.indexOf(v67Var);
            } else {
                i = -1;
            }
            if (i >= 0) {
                nm0Var.h.remove(i);
                if (l3 != null && i < l3.size()) {
                    l3.remove(i);
                }
            }
            if (nm0Var.h.isEmpty()) {
                B4(nm0Var);
                return;
            }
            int size = nm0Var.h.size();
            o4f o4fVar = this.j3;
            if (size == 1) {
                ghc ghcVar = nm0Var.b.caption;
                TL_iv.PageBlock pageBlock = (TL_iv.PageBlock) l3.get(0);
                nm0Var.b = pageBlock;
                pageBlock.caption = ghcVar;
                nm0Var.g = (v67) nm0Var.h.get(0);
                nm0Var.h = null;
                o4fVar.O(true);
                x4(nm0Var);
                return;
            }
            o4fVar.O(true);
            x4(nm0Var);
            return;
        }
        B4(nm0Var);
    }

    public final boolean B3() {
        int i;
        aq9 aq9Var = this.y3;
        if (aq9Var != null && aq9Var.w() && (i = aq9Var.p0) == aq9Var.s0 && i >= 0 && i < this.A4.size()) {
            return L4(i) instanceof kn9;
        }
        return false;
    }

    public final void B4(nm0 nm0Var) {
        ArrayList arrayList = this.w3;
        int indexOf = arrayList.indexOf(nm0Var);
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
            nm0 nm0Var = (nm0) arrayList.get(i);
            boolean z = nm0Var.i;
            ArrayList arrayList2 = nm0Var.k;
            if (!z) {
                for (int i2 = 0; i2 < arrayList2.size(); i2++) {
                    Map.EL.merge(hashMap, (Long) arrayList2.get(i2), 1, new p11((byte) 1));
                }
            }
            i++;
        }
        boolean z2 = false;
        for (int i3 = 0; i3 < arrayList.size(); i3++) {
            nm0 nm0Var2 = (nm0) arrayList.get(i3);
            ArrayList arrayList3 = nm0Var2.k;
            if (arrayList3.size() == 1 && (nm0Var2.b instanceof TL_iv.pageBlockParagraph)) {
                Long l = (Long) arrayList3.get(0);
                l.getClass();
                Integer num = (Integer) hashMap.get(l);
                if (num != null && num.intValue() == 1) {
                    TL_iv.pageBlockBlockquote pageblockblockquote = new TL_iv.pageBlockBlockquote();
                    TL_iv.RichText richText = nm0Var2.b.text;
                    if (richText == null) {
                        richText = new TL_iv.textEmpty();
                    }
                    pageblockblockquote.text = richText;
                    TL_iv.RichText richText2 = (TL_iv.RichText) this.x3.remove(l);
                    if (richText2 == null) {
                        richText2 = new TL_iv.textEmpty();
                    }
                    pageblockblockquote.caption = richText2;
                    nm0Var2.b = pageblockblockquote;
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
                nm0 nm0Var = (nm0) arrayList.get(i);
                if (nm0Var.c > 0 && nm0Var.d > 0 && !J3(nm0Var.b)) {
                    int i2 = nm0Var.c;
                    int i3 = 1;
                    for (int i4 = i - 1; i4 >= 0; i4--) {
                        nm0 nm0Var2 = (nm0) arrayList.get(i4);
                        int i5 = nm0Var2.c;
                        if (i5 < i2) {
                            break;
                        }
                        if (i5 == i2 && !J3(nm0Var2.b)) {
                            if (nm0Var2.d <= 0) {
                                break;
                            }
                            i3++;
                        }
                    }
                    nm0Var.d = i3;
                }
                i++;
            } else {
                return;
            }
        }
    }

    public final ArrayList D2() {
        TLRPC.Document document;
        v67 v67Var;
        TLRPC.Document document2;
        ArrayList arrayList = new ArrayList();
        HashSet hashSet = new HashSet();
        int i = 0;
        while (true) {
            ArrayList arrayList2 = this.w3;
            if (i < arrayList2.size()) {
                nm0 nm0Var = (nm0) arrayList2.get(i);
                if ((nm0Var.b instanceof TL_iv.pageBlockDocument) && (v67Var = nm0Var.g) != null && v67Var.b() && (document2 = nm0Var.g.h) != null) {
                    ((TL_iv.pageBlockDocument) nm0Var.b).document_id = document2.id;
                }
                for (v67 v67Var2 : W3(nm0Var)) {
                    if (v67Var2.b() && (document = v67Var2.h) != null) {
                        long j = document.id;
                        if (j != 0 && document.access_hash != 0 && hashSet.add(Long.valueOf(j))) {
                            arrayList.add(v67Var2.h);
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
        aq9 aq9Var = this.y3;
        if (aq9Var != null && aq9Var.w() && (i = aq9Var.p0) == aq9Var.s0 && C3(J4(i))) {
            return true;
        }
        return false;
    }

    public final void D4(String str) {
        aq9 aq9Var = this.y3;
        b2(aq9Var.p0, aq9Var.r0, aq9Var.s0, aq9Var.u0, str.split("\n", -1));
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
            for (v67 v67Var : W3((nm0) arrayList2.get(i))) {
                if (v67Var.b() && (document = v67Var.h) != null && hashSet.add(Long.valueOf(document.id))) {
                    arrayList.add(v67Var.h);
                }
            }
            i++;
        }
        return arrayList;
    }

    public final v67 E4(TL_iv.PageBlock pageBlock) {
        TLRPC.Photo photo;
        ArrayList<TLRPC.Photo> arrayList;
        if (pageBlock instanceof TL_iv.pageBlockAudio) {
            TLRPC.Document X2 = X2(((TL_iv.pageBlockAudio) pageBlock).audio_id);
            if (X2 != null) {
                v67 v67Var = new v67();
                v67Var.c = true;
                v67Var.a = (byte) 2;
                v67Var.h = X2;
                v67Var.i = X2;
                return v67Var;
            }
        } else if (pageBlock instanceof TL_iv.pageBlockDocument) {
            TLRPC.Document X22 = X2(((TL_iv.pageBlockDocument) pageBlock).document_id);
            if (X22 != null) {
                v67 v67Var2 = new v67();
                v67Var2.d = true;
                v67Var2.a = (byte) 2;
                v67Var2.h = X22;
                return v67Var2;
            }
        } else {
            if (pageBlock instanceof TL_iv.pageBlockVideo) {
                TL_iv.pageBlockVideo pageblockvideo = (TL_iv.pageBlockVideo) pageBlock;
                TLRPC.Document X23 = X2(pageblockvideo.video_id);
                if (X23 != null) {
                    v67 v67Var3 = new v67();
                    v67Var3.b = true;
                    v67Var3.a = (byte) 2;
                    v67Var3.h = X23;
                    v67Var3.n = pageblockvideo.spoiler;
                    for (int i = 0; i < X23.attributes.size(); i++) {
                        if (X23.attributes.get(i) instanceof TLRPC.TL_documentAttributeVideo) {
                            TLRPC.TL_documentAttributeVideo tL_documentAttributeVideo = (TLRPC.TL_documentAttributeVideo) X23.attributes.get(i);
                            v67Var3.j = tL_documentAttributeVideo.w;
                            v67Var3.k = tL_documentAttributeVideo.h;
                            return v67Var3;
                        }
                    }
                    return v67Var3;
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
                            for (v67 v67Var4 : W3((nm0) this.w3.get(i3))) {
                                if (v67Var4 != null && (photo = v67Var4.g) != null && photo.id == j) {
                                    break loop1;
                                }
                            }
                            i3++;
                        } else {
                            ylc ylcVar = this.v3;
                            if (ylcVar != null && (arrayList = ylcVar.photos) != null) {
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
                            HashMap hashMap = kr9.a;
                            synchronized (kr9.class) {
                                if (i2 == 0) {
                                    photo = null;
                                } else {
                                    photo = (TLRPC.Photo) kr9.a.get(Long.valueOf(j));
                                }
                            }
                        }
                    }
                }
                if (photo != null) {
                    v67 v67Var5 = new v67();
                    v67Var5.a = (byte) 2;
                    v67Var5.g = photo;
                    v67Var5.n = pageblockphoto.spoiler;
                    TLRPC.PhotoSize y = og4.y(photo.sizes, nm.b1(false), false, null, false);
                    if (y != null) {
                        v67Var5.j = y.w;
                        v67Var5.k = y.h;
                    }
                    return v67Var5;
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
            for (v67 v67Var : W3((nm0) arrayList2.get(i))) {
                if (v67Var.b() && (photo = v67Var.g) != null && hashSet.add(Long.valueOf(photo.id))) {
                    arrayList.add(v67Var.g);
                }
            }
            i++;
        }
        return arrayList;
    }

    public final void F4(nm0 nm0Var) {
        TL_iv.PageBlock pageBlock;
        if (this.v3 != null && nm0Var != null && (pageBlock = nm0Var.b) != null) {
            boolean G3 = G3(pageBlock);
            TL_iv.PageBlock pageBlock2 = nm0Var.b;
            if (G3) {
                ArrayList l3 = l3(pageBlock2);
                nm0Var.h = new ArrayList();
                if (l3 != null) {
                    for (int i = 0; i < l3.size(); i++) {
                        v67 E4 = E4((TL_iv.PageBlock) l3.get(i));
                        ArrayList arrayList = nm0Var.h;
                        if (E4 == null) {
                            E4 = new v67();
                        }
                        arrayList.add(E4);
                    }
                    return;
                }
                return;
            }
            v67 E42 = E4(pageBlock2);
            if (E42 != null) {
                nm0Var.g = E42;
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
                for (v67 v67Var : W3((nm0) arrayList2.get(i))) {
                    if (v67Var.b() && (photo = v67Var.g) != null && hashSet.add(Long.valueOf(photo.id))) {
                        arrayList.add(v67Var.g);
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
            nm0 nm0Var = (nm0) obj;
            boolean G3 = G3(nm0Var.b);
            TL_iv.PageBlock pageBlock = nm0Var.b;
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
                        v67 E4 = E4(pageBlock2);
                        if (E4 != null) {
                            arrayList3.add(pageBlock2);
                            arrayList4.add(E4);
                        }
                    }
                    l3.clear();
                    l3.addAll(arrayList3);
                }
                if (!arrayList4.isEmpty()) {
                    nm0Var.h = arrayList4;
                    arrayList2.add(nm0Var);
                }
            } else if (!(pageBlock instanceof TL_iv.pageBlockPhoto) && !(pageBlock instanceof TL_iv.pageBlockVideo) && !(pageBlock instanceof TL_iv.pageBlockAudio) && !(pageBlock instanceof TL_iv.pageBlockDocument)) {
                arrayList2.add(nm0Var);
            } else {
                v67 E42 = E4(pageBlock);
                if (E42 != null) {
                    nm0Var.g = E42;
                    arrayList2.add(nm0Var);
                }
            }
        }
        return arrayList2;
    }

    public final void H2() {
        bp9 bp9Var = this.U3;
        if (bp9Var != null) {
            bp9Var.h();
        }
        ArrayList arrayList = this.w3;
        SpannableStringBuilder g = sr9.g(arrayList);
        L2();
        arrayList.clear();
        HashMap hashMap = this.x3;
        hashMap.clear();
        this.v3 = null;
        b3(arrayList, sr9.b(g), hashMap);
        this.j3.O(false);
        bp9 bp9Var2 = this.U3;
        if (bp9Var2 != null) {
            bp9Var2.h();
        }
        kq9 kq9Var = this.s3;
        if (kq9Var != null) {
            kq9Var.onContentChanged();
            kq9Var.e0();
        }
    }

    public final void H4(int i, int i2, int i3) {
        do9 editText;
        if (i >= 0) {
            View m = this.i3.m(i);
            if (m instanceof hu9) {
                hu9 hu9Var = (hu9) m;
                if (i2 == 1 && hu9Var.l()) {
                    editText = hu9Var.getAuthorEditText();
                } else {
                    editText = hu9Var.getEditText();
                }
                editText.Q();
                editText.setSelection(Math.max(0, Math.min(i3, editText.length())));
            } else if (m instanceof ut9) {
                ut9 ut9Var = (ut9) m;
                do9 m2 = ut9Var.m(i2);
                if (m2 == null) {
                    m2 = ut9Var.m(0);
                }
                if (m2 != null) {
                    m2.Q();
                    m2.setSelection(Math.max(0, Math.min(i3, m2.length())));
                }
            } else if (m instanceof kn9) {
                do9 captionEditText = ((kn9) m).getCaptionEditText();
                captionEditText.Q();
                captionEditText.setSelection(Math.max(0, Math.min(i3, captionEditText.length())));
            }
        }
    }

    public final nm0 I2() {
        int i;
        nm0 J4;
        nm0 V2 = V2();
        if (V2 != null) {
            return V2;
        }
        aq9 aq9Var = this.y3;
        if (aq9Var != null && (i = aq9Var.p0) >= 0 && (J4 = J4(i)) != null) {
            return J4;
        }
        return null;
    }

    public final void I4() {
        for (int i = 0; i < getChildCount(); i++) {
            View childAt = getChildAt(i);
            if (childAt instanceof an9) {
                an9 an9Var = (an9) childAt;
                an9Var.b.a(an9Var.a, new tb9(an9Var, (byte) 4));
            }
        }
        invalidate();
    }

    public final void J2() {
        ArrayList arrayList;
        aq9 aq9Var = this.y3;
        int i = aq9Var.p0;
        int i2 = aq9Var.r0;
        int i3 = aq9Var.s0;
        if (!b2(i, i2, i3, aq9Var.u0, new String[]{""})) {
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
                nm0 nm0Var = (nm0) arrayList3.get(max);
                if (nm0Var.t == 0 && arrayList.indexOf(nm0Var) >= 0) {
                    arrayList2.add(nm0Var);
                }
                max++;
            }
            if (!arrayList2.isEmpty()) {
                bp9 bp9Var = this.U3;
                if (bp9Var != null) {
                    bp9Var.d();
                }
                int indexOf = arrayList.indexOf(arrayList2.get(0));
                arrayList.removeAll(arrayList2);
                if (arrayList.isEmpty()) {
                    arrayList.add(new nm0(new TL_iv.pageBlockParagraph(), 0, 0));
                }
                HashMap hashMap = this.x3;
                if (!hashMap.isEmpty()) {
                    HashSet hashSet = new HashSet();
                    for (int i4 = 0; i4 < arrayList.size(); i4++) {
                        hashSet.addAll(((nm0) arrayList.get(i4)).k);
                    }
                    hashMap.keySet().retainAll(hashSet);
                }
                C2();
                b4();
                C4();
                aq9Var.e(false);
                this.j3.O(false);
                bp9 bp9Var2 = this.U3;
                if (bp9Var2 != null) {
                    bp9Var2.h();
                }
                post(new ip9(this, (nm0) arrayList.get(Math.max(0, Math.min(indexOf, arrayList.size() - 1))), (byte) 0));
            }
        }
    }

    public final nm0 J4(int i) {
        if (i >= 0) {
            ArrayList arrayList = this.A4;
            if (i < arrayList.size()) {
                return (nm0) arrayList.get(i);
            }
            return null;
        }
        return null;
    }

    public final boolean K2() {
        aq9 aq9Var = this.y3;
        if (aq9Var != null && aq9Var.w()) {
            aq9Var.e(false);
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
        arrayList.add(new nm0(new TL_iv.pageBlockHeading1(), 0, 0));
        arrayList.add(new nm0(new TL_iv.pageBlockParagraph(), 0, 0));
        this.j3.O(false);
    }

    public final void L2() {
        aq9 aq9Var = this.y3;
        if (aq9Var != null) {
            aq9Var.e(true);
        }
        R2();
        s3();
        IdentityHashMap identityHashMap = this.k4;
        for (qr9 qr9Var : identityHashMap.values()) {
            qr9Var.b();
        }
        identityHashMap.clear();
        IdentityHashMap identityHashMap2 = this.l4;
        for (lr9 lr9Var : identityHashMap2.values()) {
            lr9Var.a();
        }
        identityHashMap2.clear();
    }

    public final boolean L3() {
        int i;
        nm0 J4;
        aq9 aq9Var = this.y3;
        if (aq9Var != null && aq9Var.w() && (i = aq9Var.p0) == aq9Var.s0 && i >= 0 && i < this.A4.size() && aq9Var.q0 == 1 && aq9Var.t0 == 1 && (J4 = J4(i)) != null && hu9.n(J4.b)) {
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
            if (C3((nm0) arrayList.get(i3))) {
                i2++;
            } else if (((nm0) arrayList.get(i3)).i) {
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
                    nm0 nm0Var = (nm0) arrayList.get(i);
                    if (!nm0Var.i && !C3(nm0Var)) {
                        if (!nm0Var.k.isEmpty() || hu9.n(nm0Var.b)) {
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
        aq9 aq9Var = this.y3;
        if (aq9Var != null && aq9Var.w()) {
            int indexOf = arrayList.indexOf(J4(aq9Var.p0));
            int indexOf2 = arrayList.indexOf(J4(aq9Var.s0));
            if (indexOf >= 0 && indexOf2 >= 0) {
                return new int[]{Math.min(indexOf, indexOf2), Math.max(indexOf, indexOf2)};
            }
            return null;
        }
        nm0 V2 = V2();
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

    public final do9 N2(int i) {
        if (!C3(J4(i))) {
            return null;
        }
        View L4 = L4(i);
        if (!(L4 instanceof rn9)) {
            return null;
        }
        return ((rn9) L4).getEditText();
    }

    public final boolean N3() {
        aq9 aq9Var = this.y3;
        if (aq9Var != null && aq9Var.w()) {
            int i = aq9Var.p0;
            int i2 = aq9Var.s0;
            if (i >= 0 && i2 >= 0 && i2 >= i) {
                boolean z = false;
                while (i <= i2) {
                    nm0 J4 = J4(i);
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
        aq9 aq9Var = this.y3;
        if (aq9Var != null && aq9Var.w()) {
            if (Q3()) {
                int i5 = aq9Var.p0;
                int i6 = aq9Var.q0;
                int i7 = aq9Var.t0;
                int i8 = aq9Var.r0;
                int i9 = aq9Var.u0;
                for (int i10 = i6; i10 <= i7; i10++) {
                    do9 Z4 = Z4(i5, i10);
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
                do9 N2 = N2(aq9Var.p0);
                if (N2 != null && Math.max(0, Math.min(Math.min(aq9Var.r0, aq9Var.u0), N2.length())) < Math.max(0, Math.min(Math.max(aq9Var.r0, aq9Var.u0), N2.length()))) {
                    return true;
                }
            } else if (B3()) {
                do9 x2 = x2(aq9Var.p0);
                if (x2 != null) {
                    int i11 = aq9Var.r0;
                    int i12 = aq9Var.u0;
                    if (Math.max(0, Math.min(Math.min(i11, i12), x2.length())) < Math.max(0, Math.min(Math.max(i11, i12), x2.length()))) {
                        return true;
                    }
                }
            } else {
                boolean L3 = L3();
                int i13 = aq9Var.p0;
                if (L3) {
                    do9 t4 = t4(i13);
                    if (t4 != null) {
                        int i14 = aq9Var.r0;
                        int i15 = aq9Var.u0;
                        if (Math.max(0, Math.min(Math.min(i14, i15), t4.length())) < Math.max(0, Math.min(Math.max(i14, i15), t4.length()))) {
                            return true;
                        }
                    }
                } else {
                    int i16 = aq9Var.s0;
                    int i17 = aq9Var.r0;
                    int i18 = aq9Var.u0;
                    if (i13 >= 0 && i16 >= 0 && i16 >= i13 && i16 < this.A4.size()) {
                        for (int i19 = i13; i19 <= i16; i19++) {
                            nm0 J4 = J4(i19);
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
        kq9 kq9Var = this.s3;
        if (kq9Var != null) {
            kq9Var.N();
        }
    }

    public final boolean O3(int r8, int r9, int r10, int r11, int r12) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.mq9.O3(int, int, int, int, int):boolean");
    }

    public final int[] O4() {
        aq9 aq9Var = this.y3;
        if (aq9Var != null) {
            int i = aq9Var.p0;
            int i2 = aq9Var.s0;
            if (i >= 0 && i2 >= 0) {
                nm0 J4 = J4(i);
                nm0 J42 = J4(i2);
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
        kq9 kq9Var = this.s3;
        if (kq9Var != null) {
            kq9Var.a0();
        }
        I4();
    }

    public final boolean P3(int i, int i2, int i3, int i4, int i5, int i6) {
        int i7;
        int i8;
        boolean z = false;
        for (int i9 = i3; i9 <= i5; i9++) {
            do9 Z4 = Z4(i2, i9);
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

    public final void P4(do9 do9Var) {
        do9Var.g2 = this.u3;
        do9Var.E(new b92(this, (byte) 4));
    }

    @Override
    public final void Q1(kg9 kg9Var) {
        kq9 kq9Var = this.s3;
        if (kq9Var != null && kg9Var != null) {
            View view = kg9Var.a;
            int[] iArr = new int[2];
            view.getLocationOnScreen(iArr);
            view.getWidth();
            this.e4 = kq9Var.b(view.getHeight() + iArr[1]);
        }
    }

    public final boolean Q3() {
        aq9 aq9Var = this.y3;
        if (aq9Var != null && aq9Var.w()) {
            int i = aq9Var.p0;
            int i2 = aq9Var.s0;
            nm0 J4 = J4(i);
            if (i == i2 && J4 != null && (J4.b instanceof TL_iv.pageBlockTable)) {
                return true;
            }
            return false;
        }
        return false;
    }

    public final void Q4(defpackage.ut9 r36) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.mq9.Q4(ut9):void");
    }

    @Override
    public final void R1(kg9 kg9Var) {
        nm0 nm0Var = this.d4;
        this.d4 = null;
        this.e4 = false;
        if (nm0Var != null) {
            bp9 bp9Var = this.U3;
            if (bp9Var != null) {
                bp9Var.d();
            }
            B4(nm0Var);
            bp9 bp9Var2 = this.U3;
            if (bp9Var2 != null) {
                bp9Var2.h();
            }
            kq9 kq9Var = this.s3;
            if (kq9Var != null) {
                kq9Var.onContentChanged();
            }
        } else if (kg9Var != null) {
            View view = kg9Var.a;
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
        g16 g16Var = this.u4;
        if (g16Var != null) {
            this.u4 = null;
            g16Var.v();
        }
        ut9 ut9Var = this.t4;
        if (ut9Var != null) {
            LinkedHashSet linkedHashSet = ut9Var.L;
            if (!linkedHashSet.isEmpty()) {
                linkedHashSet.clear();
                ut9Var.w.invalidate();
                ut9Var.v();
            }
            this.t4 = null;
        }
        this.w4 = -1;
        this.v4 = -1;
        setEditTextsLocked(false);
    }

    public final boolean R3() {
        ss ssVar = gj7.w1(this.q3).r4;
        int i = 0;
        int i2 = 0;
        while (true) {
            ArrayList arrayList = this.w3;
            if (i >= arrayList.size()) {
                break;
            }
            i2 += W3((nm0) arrayList.get(i)).size();
            i++;
        }
        ArrayList e3 = e3();
        ?? obj = new Object();
        obj.d = i2;
        obj.b = e3.size() + obj.b;
        for (int i3 = 0; i3 < e3.size(); i3++) {
            cp9.b((TL_iv.PageBlock) e3.get(i3), 1, obj);
        }
        if (obj.a > ssVar.m0.f() || obj.b > ssVar.n0.f() || obj.c > ssVar.o0.f() || obj.d > ssVar.p0.f() || obj.e > ssVar.q0.f()) {
            return false;
        }
        return true;
    }

    public final hu9 R4() {
        aq9 aq9Var = this.y3;
        if (aq9Var != null && aq9Var.w()) {
            int i = aq9Var.p0;
            int i2 = aq9Var.s0;
            nm0 J4 = J4(i);
            if (i == i2 && J4 != null && F3(J4.b)) {
                return z2(i);
            }
            return null;
        }
        return null;
    }

    @Override
    public final void S1(kg9 kg9Var) {
        int b;
        d3f G;
        nm0 nm0Var = null;
        if (kg9Var != null && (b = kg9Var.b()) >= 0 && (G = this.j3.G(b)) != null) {
            Object obj = G.H;
            if (obj instanceof nm0) {
                nm0Var = (nm0) obj;
            }
        }
        this.d4 = nm0Var;
        this.e4 = false;
        kq9 kq9Var = this.s3;
        if (kq9Var != null) {
            kq9Var.G();
        }
    }

    public final Editable S4(int i, int i2, int i3, int i4) {
        if (i == i3) {
            if (C3(J4(i))) {
                do9 N2 = N2(i);
                if (N2 != null) {
                    return N2.getText();
                }
                return null;
            } else if (L3()) {
                do9 t4 = t4(i);
                if (t4 != null) {
                    return t4.getText();
                }
                return null;
            } else {
                nm0 J4 = J4(i);
                if (J4 != null && F3(J4.b)) {
                    int m2 = m2(i);
                    if (g59.y(i2, i4, m2, 0) < g59.w(i2, i4, m2, 0)) {
                        hu9 z2 = z2(i);
                        if (z2 != null) {
                            return z2.getEditText().getText();
                        }
                        return hu9.z(J4.b);
                    }
                    return null;
                }
                return null;
            }
        }
        return null;
    }

    public final org.telegram.tgnet.tl.TL_iv.PageBlock T4(defpackage.nm0 r3, int r4, int r5) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.mq9.T4(nm0, int, int):org.telegram.tgnet.tl.TL_iv$PageBlock");
    }

    public final do9 U2() {
        View findFocus = findFocus();
        if (findFocus instanceof do9) {
            return (do9) findFocus;
        }
        for (int i = 0; i < getChildCount(); i++) {
            View childAt = getChildAt(i);
            if (childAt instanceof hu9) {
                return ((hu9) childAt).getEditText();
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
                int length = hu9.y(((nm0) arrayList.get(i2)).b).length();
                if (i <= i3 + length) {
                    return new int[]{i2, i - i3};
                }
                i3 += length + 1;
                i2++;
            } else {
                int size2 = arrayList.size() - 1;
                return new int[]{size2, hu9.y(((nm0) this.Y3.get(size2)).b).length()};
            }
        }
    }

    public final boolean U4(int r10, int r11, int r12, int r13, java.util.ArrayList r14) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.mq9.U4(int, int, int, int, java.util.ArrayList):boolean");
    }

    public final boolean V1(nm0 nm0Var, nm0 nm0Var2, int i) {
        float f;
        if (F3(nm0Var.b)) {
            TL_iv.PageBlock pageBlock = nm0Var2.b;
            ArrayList arrayList = nm0Var2.k;
            if (F3(pageBlock)) {
                View L1 = L1(nm0Var2);
                if (L1 instanceof hu9) {
                    do9 editText = ((hu9) L1).getEditText();
                    if (editText.isFocused()) {
                        SpannableStringBuilder z = hu9.z(nm0Var.b);
                        Paint.FontMetricsInt fontMetricsInt = editText.getPaint().getFontMetricsInt();
                        if (H3(nm0Var.b)) {
                            f = 0.85f;
                        } else {
                            f = 1.0f;
                        }
                        CharSequence n = nz3.n(z, fontMetricsInt, false, null, 0, f, 0);
                        int length = n.length();
                        Editable text = editText.getText();
                        if (text != null && n.length() != 0) {
                            editText.m2 = true;
                            text.insert(0, n);
                            editText.m2 = false;
                        }
                        hu9.b(nm0Var.b, editText.getText());
                        nm0Var2.b = nm0Var.b;
                        nm0Var2.c = nm0Var.c;
                        nm0Var2.d = nm0Var.d;
                        nm0Var2.e = nm0Var.e;
                        nm0Var2.f = nm0Var.f;
                        arrayList.clear();
                        arrayList.addAll(nm0Var.k);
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

    public final nm0 V2() {
        for (int i = 0; i < getChildCount(); i++) {
            View childAt = getChildAt(i);
            if (childAt instanceof hu9) {
                hu9 hu9Var = (hu9) childAt;
                if (hu9Var.getEditText().isFocused() || (hu9Var.l() && hu9Var.h.isFocused())) {
                    return hu9Var.getRow();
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
                nm0 nm0Var = (nm0) arrayList.get(i3);
                if (C3(nm0Var)) {
                    i2++;
                } else if (nm0Var.i && i2 - 1 == 0) {
                    return i3;
                }
                i3++;
            } else {
                return arrayList.size();
            }
        }
    }

    public final void V4(View view) {
        kg9 W;
        int b;
        if (view != null && this.k3 != null && this.n3 && (W = W(view)) != null && (b = W.b()) >= 0 && this.j3.H(b) >= 0) {
            this.L3 = true;
            aq9 aq9Var = this.y3;
            if (aq9Var.w()) {
                aq9Var.e(false);
            }
            try {
                view.performHapticFeedback(0);
            } catch (Exception unused) {
            }
            this.k3.s(W);
        }
    }

    public final void W1(org.telegram.tgnet.tl.TL_iv.PageBlock r9) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.mq9.W1(org.telegram.tgnet.tl.TL_iv$PageBlock):void");
    }

    public final ut9 W2() {
        View findFocus = findFocus();
        if (findFocus instanceof do9) {
            return Z2((do9) findFocus);
        }
        return null;
    }

    public final void W4(nm0 nm0Var, v67 v67Var, uu6 uu6Var) {
        float f;
        qr9 qr9Var = (qr9) this.k4.remove(v67Var);
        if (qr9Var != null) {
            qr9Var.b();
        }
        IdentityHashMap identityHashMap = this.l4;
        lr9 lr9Var = (lr9) identityHashMap.remove(v67Var);
        if (lr9Var != null) {
            lr9Var.a();
        }
        v67Var.a = (byte) 1;
        v67Var.f = 0.0f;
        lr9 lr9Var2 = new lr9(this.q3, uu6Var, new wa7((Object) this, (Object) v67Var, (Object) nm0Var, false, (byte) 10));
        identityHashMap.put(v67Var, lr9Var2);
        if (!lr9Var2.f && !lr9Var2.h && !lr9Var2.n) {
            lr9Var2.f = true;
            int i = uu6Var.F;
            int i2 = uu6Var.G;
            if (i <= 0 || i2 <= 0) {
                try {
                    BitmapFactory.Options options = new BitmapFactory.Options();
                    options.inJustDecodeBounds = true;
                    BitmapFactory.decodeFile(uu6Var.I, options);
                    i = options.outWidth;
                    i2 = options.outHeight;
                } catch (Exception unused) {
                }
            }
            daf dafVar = null;
            r4 = null;
            ArrayList arrayList = null;
            dafVar = null;
            if (i > 0 && i2 > 0) {
                int i3 = uu6Var.J;
                if (i3 == 90 || i3 == 270) {
                    int i4 = i2;
                    i2 = i;
                    i = i4;
                }
                daf dafVar2 = new daf();
                dafVar2.a = 0L;
                dafVar2.d = 0.0f;
                long j = 3000;
                dafVar2.b = Math.min(3000L, uu6Var.t);
                while (true) {
                    long j2 = dafVar2.b;
                    if (j2 > 0) {
                        if (j2 < 1000) {
                            dafVar2.b = j2 << 1;
                        } else {
                            j = j2;
                            break;
                        }
                    } else {
                        dafVar2.b = 3000L;
                        break;
                    }
                }
                dafVar2.e = (float) j;
                dafVar2.f = 1;
                dafVar2.g = 0;
                dafVar2.o = uu6Var.I;
                dafVar2.q = (int) ((f / 1000.0f) * 115200.0f);
                dafVar2.r = j;
                dafVar2.n = 30;
                dafVar2.w = j;
                dafVar2.B = uu6Var.o;
                String str = uu6Var.k;
                if (str != null) {
                    dafVar2.C = str;
                    ArrayList arrayList2 = uu6Var.q;
                    if (arrayList2 != null && !arrayList2.isEmpty()) {
                        arrayList = uu6Var.q;
                    }
                    dafVar2.H = arrayList;
                } else {
                    dafVar2.C = uu6Var.j;
                    dafVar2.H = uu6Var.p;
                }
                dafVar2.J = true;
                nu6 nu6Var = uu6Var.A;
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
                    i7 = g59.e(i7, 16.0f, 1) << 4;
                }
                if (i8 % 16 != 0) {
                    i8 = g59.e(i8, 16.0f, 1) << 4;
                }
                dafVar2.k = i7;
                dafVar2.h = i7;
                dafVar2.l = i8;
                dafVar2.i = i8;
                dafVar2.m = -1;
                dafVar2.u = true;
                dafVar2.c = 0L;
                dafVar = dafVar2;
            }
            lr9Var2.d = dafVar;
            if (dafVar != null && dafVar.b()) {
                TLRPC.TL_message tL_message = new TLRPC.TL_message();
                tL_message.id = 1;
                String absolutePath = new File(og4.B(4), "rich_anim_" + fna.p() + ".mp4").getAbsolutePath();
                lr9Var2.e = absolutePath;
                tL_message.attachPath = absolutePath;
                xa7 xa7Var = new xa7(lr9Var2.a, tL_message, null, false, false);
                lr9Var2.c = xa7Var;
                xa7Var.r0 = lr9Var2.d;
                yv7 f4 = yv7.f(lr9Var2.a);
                f4.a(lr9Var2, yv7.c2);
                f4.a(lr9Var2, yv7.d2);
                f4.a(lr9Var2, yv7.e2);
                MediaController.x().e0(lr9Var2.c, false, false, false);
                return;
            }
            lr9Var2.b();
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
            for (v67 v67Var : W3((nm0) this.w3.get(i3))) {
                if (v67Var != null && (document = v67Var.h) != null && document.id == j) {
                    return document;
                }
            }
        }
        ylc ylcVar = this.v3;
        if (ylcVar != null && (arrayList = ylcVar.documents) != null) {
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
        HashMap hashMap = kr9.a;
        synchronized (kr9.class) {
            if (i != 0) {
                document2 = (TLRPC.Document) kr9.b.get(Long.valueOf(j));
            }
        }
        return document2;
    }

    public final void X4(nm0 nm0Var, v67 v67Var, String str, boolean z, int i, int i2, int i3) {
        IdentityHashMap identityHashMap = this.k4;
        qr9 qr9Var = (qr9) identityHashMap.remove(v67Var);
        if (qr9Var != null) {
            qr9Var.b();
        }
        qr9 qr9Var2 = new qr9(this.q3, str, z, i, i2, i3, new zp9(this, v67Var, nm0Var));
        identityHashMap.put(v67Var, qr9Var2);
        qr9Var2.d();
    }

    public final void Y1(nm0 nm0Var, uu6 uu6Var) {
        TL_iv.PageBlock pageblockvideo;
        mq9 mq9Var;
        if (nm0Var != null && I3(nm0Var.b)) {
            String str = uu6Var.h;
            if (str == null) {
                str = uu6Var.I;
            }
            String str2 = str;
            if (!TextUtils.isEmpty(str2)) {
                bp9 bp9Var = this.U3;
                if (bp9Var != null) {
                    bp9Var.d();
                }
                v67 Z3 = Z3(uu6Var, str2);
                boolean c = lr9.c(uu6Var);
                if (!uu6Var.b && !c) {
                    pageblockvideo = new TL_iv.pageBlockPhoto();
                } else {
                    pageblockvideo = new TL_iv.pageBlockVideo();
                }
                if (G3(nm0Var.b)) {
                    l3(nm0Var.b).add(pageblockvideo);
                    ArrayList arrayList = nm0Var.h;
                    if (arrayList == null) {
                        arrayList = new ArrayList();
                        nm0Var.h = arrayList;
                    }
                    arrayList.add(Z3);
                } else {
                    v67 v67Var = nm0Var.g;
                    if (v67Var != null && v67Var.a != 0) {
                        TL_iv.pageBlockCollage pageblockcollage = new TL_iv.pageBlockCollage();
                        pageblockcollage.caption = nm0Var.b.caption;
                        jn9.d(pageblockcollage);
                        ArrayList<TL_iv.PageBlock> arrayList2 = new ArrayList<>();
                        pageblockcollage.items = arrayList2;
                        arrayList2.add(nm0Var.b);
                        pageblockcollage.items.add(pageblockvideo);
                        ArrayList arrayList3 = new ArrayList();
                        nm0Var.h = arrayList3;
                        arrayList3.add(nm0Var.g);
                        nm0Var.h.add(Z3);
                        nm0Var.g = null;
                        nm0Var.b = pageblockcollage;
                    } else {
                        nm0Var.b = pageblockvideo;
                        nm0Var.g = Z3;
                    }
                }
                this.j3.O(false);
                x4(nm0Var);
                if (c) {
                    W4(nm0Var, Z3, uu6Var);
                    mq9Var = this;
                } else {
                    mq9Var = this;
                    mq9Var.X4(nm0Var, Z3, str2, uu6Var.b, uu6Var.F, uu6Var.G, uu6Var.E);
                }
                bp9 bp9Var2 = mq9Var.U3;
                if (bp9Var2 != null) {
                    bp9Var2.h();
                }
                mq9Var.s3.onContentChanged();
            }
        }
    }

    public final int Y2(int i, int i2) {
        while (i >= 0) {
            ArrayList arrayList = this.w3;
            if (i >= arrayList.size()) {
                break;
            }
            nm0 nm0Var = (nm0) arrayList.get(i);
            if (!nm0Var.i) {
                int i3 = -1;
                int i4 = 0;
                for (int i5 = 0; i5 < i; i5++) {
                    nm0 nm0Var2 = (nm0) arrayList.get(i5);
                    if (C3(nm0Var2)) {
                        i4++;
                        if (i3 == -1 && !((TL_iv.pageBlockDetails) nm0Var2.b).open) {
                            i3 = i4;
                        }
                    } else if (nm0Var2.i) {
                        if (i3 != -1 && i4 == i3) {
                            i3 = -1;
                        }
                        i4--;
                    }
                }
                if (i3 == -1) {
                    TL_iv.PageBlock pageBlock = nm0Var.b;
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

    public final Editable Y4(nm0 nm0Var) {
        View L1 = L1(nm0Var);
        if (L1 instanceof hu9) {
            return ((hu9) L1).getEditText().getText();
        }
        return hu9.z(nm0Var.b);
    }

    public final void Z1(ylc ylcVar) {
        ArrayList<TL_iv.PageBlock> arrayList;
        int indexOf;
        if (ylcVar != null && (arrayList = ylcVar.blocks) != null && !arrayList.isEmpty()) {
            bp9 bp9Var = this.U3;
            if (bp9Var != null) {
                bp9Var.d();
            }
            ylc ylcVar2 = this.v3;
            if (ylcVar2 == null) {
                this.v3 = ylcVar;
            } else {
                ArrayList<TLRPC.Photo> arrayList2 = ylcVar.photos;
                if (arrayList2 != null) {
                    ylcVar2.photos.addAll(arrayList2);
                }
                ArrayList<TLRPC.Document> arrayList3 = ylcVar.documents;
                if (arrayList3 != null) {
                    this.v3.documents.addAll(arrayList3);
                }
            }
            ArrayList arrayList4 = new ArrayList();
            b3(arrayList4, ylcVar.blocks, this.x3);
            if (!arrayList4.isEmpty()) {
                for (int i = 0; i < arrayList4.size(); i++) {
                    F4((nm0) arrayList4.get(i));
                }
                ArrayList arrayList5 = this.w3;
                int size = arrayList5.size();
                nm0 V2 = V2();
                if (V2 != null && (indexOf = arrayList5.indexOf(V2)) >= 0) {
                    TL_iv.PageBlock pageBlock = V2.b;
                    if ((pageBlock instanceof TL_iv.pageBlockParagraph) && hu9.y(pageBlock).isEmpty()) {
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
                bp9 bp9Var2 = this.U3;
                if (bp9Var2 != null) {
                    bp9Var2.h();
                }
                kq9 kq9Var = this.s3;
                if (kq9Var != null) {
                    kq9Var.onContentChanged();
                }
            }
        }
    }

    public final do9 Z4(int i, int i2) {
        View L4 = L4(i);
        if (!(L4 instanceof ut9)) {
            return null;
        }
        return ((ut9) L4).m(i2);
    }

    public final nm0 a2(nm0 nm0Var, int i) {
        int i2;
        ArrayList arrayList = this.A4;
        int indexOf = arrayList.indexOf(nm0Var);
        if (indexOf >= 0 && (i2 = indexOf + i) >= 0 && i2 < arrayList.size()) {
            nm0 nm0Var2 = (nm0) arrayList.get(i2);
            if (nm0Var2.t != 0) {
                return nm0Var2;
            }
            return null;
        }
        return null;
    }

    public final void a3() {
        for (int i = 0; i < getChildCount(); i++) {
            View childAt = getChildAt(i);
            if (childAt instanceof hu9) {
                hu9 hu9Var = (hu9) childAt;
                hu9Var.f.L();
                hu9Var.h.L();
            } else if (childAt instanceof kn9) {
                ((kn9) childAt).getCaptionEditText().L();
            } else if (childAt instanceof rn9) {
                ((rn9) childAt).getEditText().L();
            }
        }
    }

    public final nm0 a4(int i, int i2) {
        while (i >= 0) {
            ArrayList arrayList = this.A4;
            if (i < arrayList.size()) {
                nm0 nm0Var = (nm0) arrayList.get(i);
                if (!nm0Var.i) {
                    if (nm0Var.t == 0) {
                        TL_iv.PageBlock pageBlock = nm0Var.b;
                        if (J3(pageBlock) && !q3(pageBlock) && !(pageBlock instanceof TL_iv.pageBlockTable)) {
                        }
                    }
                    return nm0Var;
                }
                i += i2;
            } else {
                return null;
            }
        }
        return null;
    }

    public final boolean b2(int r21, int r22, int r23, int r24, java.lang.String[] r25) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.mq9.b2(int, int, int, int, java.lang.String[]):boolean");
    }

    public final void b4() {
        int i = 0;
        while (true) {
            ArrayList arrayList = this.w3;
            if (i < arrayList.size()) {
                nm0 nm0Var = (nm0) arrayList.get(i);
                if (!nm0Var.k.isEmpty() && hu9.n(nm0Var.b)) {
                    long a = nn9.a();
                    TL_iv.RichText i2 = hu9.i(nm0Var.b);
                    if (i2 != null && !(i2 instanceof TL_iv.textEmpty)) {
                        this.x3.put(Long.valueOf(a), i2);
                    }
                    nm0Var.k.add(Long.valueOf(a));
                    TL_iv.pageBlockParagraph pageblockparagraph = new TL_iv.pageBlockParagraph();
                    pageblockparagraph.text = nm0Var.b.text;
                    nm0Var.b = pageblockparagraph;
                }
                i++;
            } else {
                return;
            }
        }
    }

    public final void c2() {
        hu9 hu9Var;
        nm0 nm0Var;
        eu9 eu9Var;
        this.j3.T();
        for (int i = 0; i < getChildCount(); i++) {
            View childAt = getChildAt(i);
            if ((childAt instanceof hu9) && (nm0Var = (hu9Var = (hu9) childAt).y) != null && (eu9Var = hu9Var.H) != null) {
                hu9Var.d(nm0Var, eu9Var, hu9Var.I);
            }
        }
    }

    public final void c4(nm0 nm0Var) {
        ArrayList arrayList = this.w3;
        int indexOf = arrayList.indexOf(nm0Var);
        if (indexOf < 0) {
            return;
        }
        bp9 bp9Var = this.U3;
        if (bp9Var != null) {
            bp9Var.d();
        }
        nm0 nm0Var2 = new nm0(new TL_iv.pageBlockParagraph(), 0, 0);
        nm0Var2.k.addAll(nm0Var.k);
        arrayList.add(indexOf + 1, nm0Var2);
        C4();
        this.j3.O(false);
        bp9 bp9Var2 = this.U3;
        if (bp9Var2 != null) {
            bp9Var2.h();
        }
        post(new ip9(this, nm0Var2, (byte) 24));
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
                    bp9 bp9Var = this.U3;
                    if (bp9Var != null) {
                        bp9Var.d();
                    }
                    if (M3(i, i2)) {
                        for (int i3 = i; i3 <= i2; i3++) {
                            nm0 nm0Var = (nm0) arrayList.get(i3);
                            boolean z2 = nm0Var.i;
                            ArrayList arrayList2 = nm0Var.k;
                            if (!z2 && !C3(nm0Var)) {
                                if (hu9.n(nm0Var.b)) {
                                    TL_iv.pageBlockParagraph pageblockparagraph = new TL_iv.pageBlockParagraph();
                                    pageblockparagraph.text = nm0Var.b.text;
                                    nm0Var.b = pageblockparagraph;
                                } else if (!arrayList2.isEmpty()) {
                                    rh4.v(1, arrayList2);
                                }
                            }
                        }
                    } else {
                        long a = nn9.a();
                        for (int i4 = i; i4 <= i2; i4++) {
                            nm0 nm0Var2 = (nm0) arrayList.get(i4);
                            boolean z3 = nm0Var2.i;
                            ArrayList arrayList3 = nm0Var2.k;
                            if (!z3 && !C3(nm0Var2)) {
                                if (hu9.n(nm0Var2.b)) {
                                    long a2 = nn9.a();
                                    TL_iv.RichText i5 = hu9.i(nm0Var2.b);
                                    if (i5 != null && !(i5 instanceof TL_iv.textEmpty)) {
                                        this.x3.put(Long.valueOf(a2), i5);
                                    }
                                    arrayList3.add(Long.valueOf(a2));
                                    TL_iv.pageBlockParagraph pageblockparagraph2 = new TL_iv.pageBlockParagraph();
                                    pageblockparagraph2.text = nm0Var2.b.text;
                                    nm0Var2.b = pageblockparagraph2;
                                }
                                arrayList3.add(0, Long.valueOf(a));
                            }
                        }
                    }
                    C2();
                    b4();
                    C4();
                    aq9 aq9Var = this.y3;
                    if (aq9Var != null && aq9Var.w()) {
                        z = true;
                    } else {
                        z = false;
                    }
                    nm0 nm0Var3 = (nm0) arrayList.get(Math.max(0, Math.min(i, arrayList.size() - 1)));
                    nm0 nm0Var4 = (nm0) arrayList.get(Math.max(0, Math.min(i2, arrayList.size() - 1)));
                    this.j3.O(false);
                    bp9 bp9Var2 = this.U3;
                    if (bp9Var2 != null) {
                        bp9Var2.h();
                    }
                    if (z) {
                        post(new d89(this, nm0Var3, nm0Var4, (byte) 8));
                    } else {
                        post(new ip9(this, nm0Var3, (byte) 16));
                    }
                }
            }
        }
    }

    public final boolean d2(int i, int i2) {
        aq9 aq9Var;
        ArrayList arrayList = this.Y3;
        if (arrayList != null && !arrayList.isEmpty()) {
            int max = Math.max(0, Math.min(i, i2));
            int max2 = Math.max(0, Math.max(i, i2));
            int[] U3 = U3(max);
            int[] U32 = U3(max2);
            nm0 nm0Var = (nm0) this.Y3.get(U3[0]);
            if (U3[0] != U32[0] && max != max2) {
                View L1 = L1(nm0Var);
                View L12 = L1(this.Y3.get(U32[0]));
                if ((L1 instanceof hu9) && (L12 instanceof hu9)) {
                    int i3 = 0;
                    while (true) {
                        ArrayList arrayList2 = this.w3;
                        int size = arrayList2.size();
                        aq9Var = this.y3;
                        if (i3 >= size) {
                            break;
                        }
                        aq9Var.W(i3, hu9.y(((nm0) arrayList2.get(i3)).b));
                        i3++;
                    }
                    hu9 hu9Var = (hu9) L1;
                    int length = hu9Var.getEditText().length();
                    if (U3[1] >= length) {
                        length = Math.max(0, length - 1);
                    }
                    if (!aq9Var.i0(hu9Var, 0, U3[1], length)) {
                        hu9Var.A();
                        return true;
                    }
                    aq9Var.a0(0, U32[1], (hu9) L12);
                    return true;
                }
            } else {
                View L13 = L1(nm0Var);
                if (L13 instanceof hu9) {
                    hu9 hu9Var2 = (hu9) L13;
                    hu9Var2.A();
                    do9 editText = hu9Var2.getEditText();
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
        mq9 mq9Var;
        int i4;
        int i5;
        mq9 mq9Var2;
        ArrayList arrayList = new ArrayList();
        int i6 = i;
        while (i6 < i2) {
            ArrayList arrayList2 = this.w3;
            nm0 nm0Var = (nm0) arrayList2.get(i6);
            boolean z3 = nm0Var.i;
            ArrayList arrayList3 = nm0Var.k;
            if (z3) {
                i6++;
            } else if (arrayList3.size() > i3) {
                Long l = (Long) arrayList3.get(i3);
                long longValue = l.longValue();
                int i7 = i6 + 1;
                while (i7 < i2) {
                    nm0 nm0Var2 = (nm0) arrayList2.get(i7);
                    if (nm0Var2.k.size() <= i3 || ((Long) nm0Var2.k.get(i3)).longValue() != longValue) {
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
            } else if (C3(nm0Var)) {
                TL_iv.pageBlockDetails pageblockdetails = (TL_iv.pageBlockDetails) nm0Var.b;
                if (pageblockdetails.title == null) {
                    pageblockdetails.title = new TL_iv.textEmpty();
                }
                int V3 = this.V3(i6);
                pageblockdetails.blocks = this.d3(i6 + 1, Math.min(V3, i2), i3, true);
                arrayList.add(pageblockdetails);
                i6 = V3 + 1;
            } else {
                int i8 = nm0Var.c;
                if (i8 <= 0) {
                    O2(nm0Var, arrayList);
                    i6++;
                    i4 = i2;
                    i5 = i3;
                    mq9Var2 = this;
                } else {
                    int[] iArr = {i6};
                    if (nm0Var.d > 0) {
                        z2 = true;
                        i4 = i2;
                        i5 = i3;
                        mq9Var = this;
                    } else {
                        z2 = false;
                        mq9Var = this;
                        i4 = i2;
                        i5 = i3;
                    }
                    TL_iv.PageBlock o2 = mq9Var.o2(i6, i8, i4, i5, z2, iArr);
                    mq9Var2 = mq9Var;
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
                this = mq9Var2;
                i2 = i4;
                i3 = i5;
            }
        }
        if (!z) {
            while (!arrayList.isEmpty() && E3((TL_iv.PageBlock) arrayList.get(0))) {
                arrayList.remove(0);
            }
            while (!arrayList.isEmpty() && E3((TL_iv.PageBlock) h50.g(1, arrayList))) {
                rh4.v(1, arrayList);
            }
        }
        return arrayList;
    }

    public final boolean d4(defpackage.nm0 r18, boolean r19) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.mq9.d4(nm0, boolean):boolean");
    }

    public final void d5(defpackage.nm0 r4, org.telegram.tgnet.tl.TL_iv.PageBlock r5, int r6, int r7, boolean r8, boolean r9) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.mq9.d5(nm0, org.telegram.tgnet.tl.TL_iv$PageBlock, int, int, boolean, boolean):void");
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        ArrayList arrayList;
        int i;
        Long l;
        nm0 nm0Var;
        View view;
        Long l2;
        int i2;
        int i3;
        ArrayList arrayList2;
        nm0 nm0Var2;
        nm0 nm0Var3;
        float f;
        nm0 nm0Var4;
        boolean z;
        nm0 nm0Var5;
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
                    nm0Var5 = (nm0) arrayList.get(U);
                } else {
                    nm0Var5 = null;
                }
                if (nm0Var5 != null) {
                    ArrayList arrayList3 = nm0Var5.k;
                    if (arrayList3.size() > i5) {
                        i5 = arrayList3.size();
                    }
                }
                i4++;
            }
            if (i5 != 0) {
                if (this.B4 == null) {
                    ij9 ij9Var = new ij9(this);
                    this.B4 = ij9Var;
                    ij9Var.a(null, null, null, this.r3, 1);
                    hwh.a(this.B4, this.r3);
                }
                int i6 = 0;
                while (i6 < i5) {
                    float f2 = 0.0f;
                    long j = 0;
                    int i7 = 0;
                    boolean z2 = false;
                    nm0 nm0Var6 = null;
                    nm0 nm0Var7 = null;
                    float f3 = 1.0f;
                    float f4 = 0.0f;
                    while (i7 <= childCount) {
                        if (i7 < childCount) {
                            View childAt = getChildAt(i7);
                            int U2 = RecyclerView.U(childAt);
                            if (U2 >= 0 && U2 < arrayList.size()) {
                                nm0Var = (nm0) arrayList.get(U2);
                            } else {
                                nm0Var = null;
                            }
                            if (nm0Var != null) {
                                ArrayList arrayList4 = nm0Var.k;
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
                            nm0Var = null;
                            view = null;
                        }
                        if (z2 && (l == null || l.longValue() != j)) {
                            int u4 = u4(i6, nm0Var6, true);
                            l2 = l;
                            int u42 = u4(i6, nm0Var7, false);
                            if (f4 - f2 <= nm.M(4.0f)) {
                                i2 = i6;
                                i3 = i5;
                                arrayList2 = arrayList;
                            } else {
                                int M = nm.M(16.0f) * i6;
                                i2 = i6;
                                int M2 = nm.M(16.0f) + M;
                                i3 = i5;
                                arrayList2 = arrayList;
                                int A = ss6.A(16.0f, getWidth(), M);
                                if (A - M2 > nm.M(8.0f)) {
                                    float floor = (float) Math.floor(fna.U0 / 3.0f);
                                    RectF rectF = nm.P;
                                    rectF.set(M2, u4 + f2, A, f4 - u42);
                                    nm0Var2 = nm0Var6;
                                    nm0Var3 = nm0Var7;
                                    this.B4.c(floor, floor, floor, f3, canvas, rectF);
                                    f = f3;
                                    this.B4.f(canvas, rectF, f);
                                    z2 = false;
                                }
                            }
                            nm0Var2 = nm0Var6;
                            nm0Var3 = nm0Var7;
                            f = f3;
                            z2 = false;
                        } else {
                            l2 = l;
                            i2 = i6;
                            i3 = i5;
                            arrayList2 = arrayList;
                            nm0Var2 = nm0Var6;
                            nm0Var3 = nm0Var7;
                            f = f3;
                        }
                        if (view != null && l2 != null) {
                            if (!z2) {
                                j = l2.longValue();
                                f2 = Float.MAX_VALUE;
                                f4 = -3.4028235E38f;
                                nm0Var4 = nm0Var;
                                z = true;
                                f = 1.0f;
                            } else {
                                nm0Var4 = nm0Var2;
                                z = z2;
                            }
                            if (nm0Var != null && nm0Var == this.d4) {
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
                            nm0Var7 = nm0Var;
                        } else {
                            nm0Var7 = nm0Var3;
                            f3 = f;
                            nm0Var4 = nm0Var2;
                        }
                        i7++;
                        nm0Var6 = nm0Var4;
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
                nm0 nm0Var = (nm0) arrayList6.get(i8);
                ArrayList arrayList7 = nm0Var.j;
                ArrayList arrayList8 = nm0Var.k;
                arrayList7.clear();
                int i9 = 1;
                if (nm0Var.i) {
                    if (!arrayList.isEmpty()) {
                        rh4.v(1, arrayList);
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
                        arrayList7.add((nn9) arrayList.get(i11));
                    }
                    int max = Math.max(i7, nm0Var.c);
                    if (max == 0) {
                        arrayList2.clear();
                        arrayList3.clear();
                        arrayList4.clear();
                        arrayList5.clear();
                    } else {
                        if (nm0Var.d > 0) {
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
                                arrayList2.add(Long.valueOf(nn9.a()));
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
                                if (((Long) arrayList5.get(i13)).longValue() != 0 && J3(nm0Var.b)) {
                                    ((Integer) arrayList4.get(i13)).getClass();
                                    ((Long) arrayList5.get(i13)).getClass();
                                } else {
                                    arrayList4.set(i13, Integer.valueOf(((Integer) arrayList4.get(i13)).intValue() + 1));
                                    arrayList5.set(i13, Long.valueOf(nm0Var.a));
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
                    if (C3(nm0Var)) {
                        boolean z2 = ((TL_iv.pageBlockDetails) nm0Var.b).open;
                        nn9.a();
                        arrayList.add(new Object());
                        arrayList2.clear();
                        arrayList3.clear();
                        arrayList4.clear();
                        arrayList5.clear();
                    }
                    if (hu9.n(nm0Var.b)) {
                        nn9.a();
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

    public final boolean e4(defpackage.nm0 r5, boolean r6) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.mq9.e4(nm0, boolean):boolean");
    }

    public final boolean e5() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.mq9.e5():boolean");
    }

    public final void f2(xa7 xa7Var) {
        TLRPC.Document I0;
        String str;
        if (xa7Var != null && (I0 = xa7Var.I0()) != null) {
            bp9 bp9Var = this.U3;
            if (bp9Var != null) {
                bp9Var.d();
            }
            TL_iv.pageBlockAudio pageblockaudio = new TL_iv.pageBlockAudio();
            boolean z = false;
            nm0 nm0Var = new nm0(pageblockaudio, 0, 0);
            v67 v67Var = new v67();
            nm0Var.g = v67Var;
            v67Var.c = true;
            long j = I0.id;
            if (j == 0 || I0.dc_id == 0 || I0.access_hash == 0) {
                z = true;
            }
            if (z) {
                TLRPC.Message message = xa7Var.k;
                if (message != null) {
                    str = message.attachPath;
                } else {
                    str = null;
                }
                if (TextUtils.isEmpty(str)) {
                    return;
                }
                v67 v67Var2 = nm0Var.g;
                v67Var2.i = I0;
                v67Var2.e = str;
                v67Var2.a = (byte) 1;
                v67Var2.f = 0.0f;
            } else {
                v67Var.h = I0;
                v67Var.i = I0;
                v67Var.a = (byte) 2;
                pageblockaudio.audio_id = j;
            }
            z3(nm0Var);
            if (z) {
                v67 v67Var3 = nm0Var.g;
                String str2 = v67Var3.e;
                IdentityHashMap identityHashMap = this.k4;
                qr9 qr9Var = (qr9) identityHashMap.remove(v67Var3);
                if (qr9Var != null) {
                    qr9Var.b();
                }
                qr9 qr9Var2 = new qr9(this.q3, str2, I0, new yp9(this, v67Var3, nm0Var));
                identityHashMap.put(v67Var3, qr9Var2);
                qr9Var2.d();
            }
            bp9 bp9Var2 = this.U3;
            if (bp9Var2 != null) {
                bp9Var2.h();
            }
            this.s3.onContentChanged();
        }
    }

    public final boolean f3() {
        nm0 nm0Var;
        ArrayList arrayList = this.w3;
        if (arrayList.isEmpty()) {
            nm0Var = null;
        } else {
            nm0Var = (nm0) h50.g(1, arrayList);
        }
        if (nm0Var != null && !J3(nm0Var.b) && !nm0Var.i && !C3(nm0Var) && !P2(nm0Var.b)) {
            if (!(L1(nm0Var) instanceof hu9)) {
                return false;
            }
            j3(nm0Var);
            return true;
        }
        bp9 bp9Var = this.U3;
        if (bp9Var != null) {
            bp9Var.d();
        }
        nm0 nm0Var2 = new nm0(new TL_iv.pageBlockParagraph(), 0, 0);
        arrayList.add(nm0Var2);
        this.j3.O(false);
        bp9 bp9Var2 = this.U3;
        if (bp9Var2 != null) {
            bp9Var2.h();
        }
        post(new ip9(this, nm0Var2, (byte) 20));
        return true;
    }

    public final void f4() {
        if (this.T3) {
            return;
        }
        bp9 bp9Var = this.U3;
        if (bp9Var != null) {
            bp9Var.h();
        }
        this.s3.w();
        y4();
    }

    public final boolean f5(android.view.View r10, float r11, float r12) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.mq9.f5(android.view.View, float, float):boolean");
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

    public final void g3(nm0 nm0Var, boolean z) {
        int i;
        View L1 = L1(nm0Var);
        if (L1 instanceof nt9) {
            do9 do9Var = ((nt9) L1).r;
            do9Var.P();
            if (z) {
                i = do9Var.length();
            } else {
                i = 0;
            }
            do9Var.setSelection(i);
            return;
        }
        h3(nm0Var, z);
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
        do9 Z4;
        int length5;
        int y5;
        int w5;
        boolean Q3 = Q3();
        aq9 aq9Var = this.y3;
        if (Q3) {
            int i = aq9Var.p0;
            int i2 = aq9Var.q0;
            if (i2 == aq9Var.t0 && (Z4 = Z4(i, i2)) != null && (y5 = g59.y(aq9Var.r0, aq9Var.u0, (length5 = Z4.length()), 0)) < (w5 = g59.w(aq9Var.r0, aq9Var.u0, length5, 0))) {
                bp9 bp9Var = this.U3;
                if (bp9Var != null) {
                    bp9Var.d();
                }
                if (ju9.h(Z4.getText(), y5, w5)) {
                    ju9.n(Z4.getText(), y5, w5);
                    Z4.f();
                    p4(i, i2);
                    bp9 bp9Var2 = this.U3;
                    if (bp9Var2 != null) {
                        bp9Var2.h();
                    }
                    y4();
                }
                Z4.Y1 = y5;
                Z4.Z1 = w5;
                Z4.D();
            }
        } else if (D3()) {
            int i3 = aq9Var.p0;
            do9 N2 = N2(i3);
            if (N2 != null && (y4 = g59.y(aq9Var.r0, aq9Var.u0, (length4 = N2.length()), 0)) < (w4 = g59.w(aq9Var.r0, aq9Var.u0, length4, 0))) {
                bp9 bp9Var3 = this.U3;
                if (bp9Var3 != null) {
                    bp9Var3.d();
                }
                if (ju9.h(N2.getText(), y4, w4)) {
                    ju9.n(N2.getText(), y4, w4);
                    N2.f();
                    n4(i3);
                    bp9 bp9Var4 = this.U3;
                    if (bp9Var4 != null) {
                        bp9Var4.h();
                    }
                    y4();
                }
                N2.Y1 = y4;
                N2.Z1 = w4;
                N2.D();
            }
        } else if (B3()) {
            int i4 = aq9Var.p0;
            do9 x2 = x2(i4);
            if (x2 != null && (y3 = g59.y(aq9Var.r0, aq9Var.u0, (length3 = x2.length()), 0)) < (w3 = g59.w(aq9Var.r0, aq9Var.u0, length3, 0))) {
                bp9 bp9Var5 = this.U3;
                if (bp9Var5 != null) {
                    bp9Var5.d();
                }
                if (ju9.h(x2.getText(), y3, w3)) {
                    ju9.n(x2.getText(), y3, w3);
                    x2.f();
                    m4(i4);
                    bp9 bp9Var6 = this.U3;
                    if (bp9Var6 != null) {
                        bp9Var6.h();
                    }
                    y4();
                }
                x2.Y1 = y3;
                x2.Z1 = w3;
                x2.D();
            }
        } else if (L3()) {
            int i5 = aq9Var.p0;
            do9 t4 = t4(i5);
            if (t4 != null && (y2 = g59.y(aq9Var.r0, aq9Var.u0, (length2 = t4.length()), 0)) < (w2 = g59.w(aq9Var.r0, aq9Var.u0, length2, 0))) {
                bp9 bp9Var7 = this.U3;
                if (bp9Var7 != null) {
                    bp9Var7.d();
                }
                if (ju9.h(t4.getText(), y2, w2)) {
                    ju9.n(t4.getText(), y2, w2);
                    t4.f();
                    o4(i5);
                    bp9 bp9Var8 = this.U3;
                    if (bp9Var8 != null) {
                        bp9Var8.h();
                    }
                    y4();
                }
                t4.Y1 = y2;
                t4.Z1 = w2;
                t4.D();
            }
        } else {
            hu9 R4 = R4();
            if (R4 == null || (y = g59.y(aq9Var.r0, aq9Var.u0, (length = R4.getEditText().length()), 0)) >= (w = g59.w(aq9Var.r0, aq9Var.u0, length, 0))) {
                return;
            }
            bp9 bp9Var9 = this.U3;
            if (bp9Var9 != null) {
                bp9Var9.d();
            }
            if (ju9.h(R4.getEditText().getText(), y, w)) {
                ju9.n(R4.getEditText().getText(), y, w);
                R4.getEditText().f();
                R4.w();
                bp9 bp9Var10 = this.U3;
                if (bp9Var10 != null) {
                    bp9Var10.h();
                }
                y4();
            }
            do9 editText = R4.getEditText();
            editText.Y1 = y;
            editText.Z1 = w;
            R4.getEditText().D();
        }
    }

    public final void g5(nm0 nm0Var, TL_iv.PageBlock pageBlock, int i, int i2, boolean z, boolean z2) {
        Editable z3;
        if (nm0Var == null) {
            nm0Var = j5();
        }
        nm0 nm0Var2 = nm0Var;
        if (nm0Var2 != null && pageBlock != null) {
            ArrayList arrayList = this.w3;
            if (arrayList.indexOf(nm0Var2) >= 0 && !C3(nm0Var2) && !nm0Var2.i) {
                TL_iv.PageBlock pageBlock2 = nm0Var2.b;
                if (pageBlock != pageBlock2 && F3(pageBlock2) && F3(pageBlock)) {
                    hu9 z22 = z2(arrayList.indexOf(nm0Var2));
                    if (z22 != null) {
                        z3 = z22.getEditText().getText();
                    } else {
                        z3 = hu9.z(nm0Var2.b);
                    }
                    hu9.b(pageBlock, z3);
                    TL_iv.RichText i3 = hu9.i(nm0Var2.b);
                    if (i3 != null && hu9.i(pageBlock) != null) {
                        if (pageBlock instanceof TL_iv.pageBlockBlockquote) {
                            ((TL_iv.pageBlockBlockquote) pageBlock).caption = i3;
                        } else if (pageBlock instanceof TL_iv.pageBlockPullquote) {
                            ((TL_iv.pageBlockPullquote) pageBlock).caption = i3;
                        }
                    }
                }
                d5(nm0Var2, pageBlock, i, i2, z, z2);
            }
        }
    }

    public do9 getFocusedEditTextOrNull() {
        View findFocus = findFocus();
        if (findFocus instanceof do9) {
            return (do9) findFocus;
        }
        return null;
    }

    public br9 getMapDelegate() {
        return this.o4;
    }

    public View getOverlayView() {
        return this.z3;
    }

    public che getTextSelectionHelper() {
        return this.y3;
    }

    public final void h2(TLRPC.Document document, String str) {
        if (document != null) {
            bp9 bp9Var = this.U3;
            if (bp9Var != null) {
                bp9Var.d();
            }
            TL_iv.pageBlockDocument pageblockdocument = new TL_iv.pageBlockDocument();
            boolean z = false;
            nm0 nm0Var = new nm0(pageblockdocument, 0, 0);
            v67 v67Var = new v67();
            nm0Var.g = v67Var;
            v67Var.d = true;
            long j = document.id;
            if (j == 0 || document.dc_id == 0 || document.access_hash == 0) {
                z = true;
            }
            if (z) {
                if (!TextUtils.isEmpty(str) && mq1.u(str)) {
                    v67 v67Var2 = nm0Var.g;
                    v67Var2.h = document;
                    v67Var2.e = str;
                    v67Var2.a = (byte) 1;
                    v67Var2.f = 0.0f;
                } else {
                    return;
                }
            } else {
                v67Var.h = document;
                v67Var.a = (byte) 2;
                pageblockdocument.document_id = j;
            }
            z3(nm0Var);
            if (z) {
                v67 v67Var3 = nm0Var.g;
                IdentityHashMap identityHashMap = this.k4;
                qr9 qr9Var = (qr9) identityHashMap.remove(v67Var3);
                if (qr9Var != null) {
                    qr9Var.b();
                }
                qr9 qr9Var2 = new qr9(this.q3, str, document, new xp9(this, v67Var3, nm0Var, str));
                identityHashMap.put(v67Var3, qr9Var2);
                qr9Var2.d();
            }
            bp9 bp9Var2 = this.U3;
            if (bp9Var2 != null) {
                bp9Var2.h();
            }
            this.s3.onContentChanged();
        }
    }

    public final void h3(nm0 nm0Var, boolean z) {
        View L1 = L1(nm0Var);
        if (L1 instanceof ut9) {
            ut9 ut9Var = (ut9) L1;
            do9 do9Var = ut9Var.r;
            hee heeVar = ut9Var.J;
            if (heeVar != null) {
                if (!z) {
                    do9Var.P();
                    do9Var.setSelection(0);
                    return;
                } else if (!heeVar.g.isEmpty()) {
                    xt9 m = ut9Var.w.m((qhc) h50.g(1, ut9Var.J.g));
                    if (m != null) {
                        do9 do9Var2 = m.a;
                        do9Var2.P();
                        do9Var2.setSelection(do9Var2.length());
                        return;
                    }
                    return;
                } else {
                    return;
                }
            }
            return;
        }
        if (z && (L1 instanceof hu9)) {
            hu9 hu9Var = (hu9) L1;
            if (hu9Var.l()) {
                hu9Var.f();
                return;
            }
        }
        do9 X3 = X3(L1);
        if (X3 == null) {
            i3(nm0Var);
            return;
        }
        X3.P();
        if (z) {
            X3.setSelection(X3.length());
        }
    }

    public final void h4(int i) {
        int i2;
        bp9 bp9Var;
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
        bp9 bp9Var2;
        int i10;
        int i11;
        int i12;
        aq9 aq9Var = this.y3;
        if (aq9Var != null && aq9Var.w()) {
            boolean Q3 = Q3();
            kq9 kq9Var = this.s3;
            int i13 = 0;
            if (Q3) {
                int i14 = aq9Var.p0;
                int i15 = aq9Var.q0;
                int i16 = aq9Var.t0;
                int i17 = aq9Var.r0;
                int i18 = aq9Var.u0;
                boolean P3 = P3(i, i14, i15, i17, i16, i18);
                if (!P3) {
                    i9 = B2(i);
                } else {
                    i9 = 0;
                }
                bp9 bp9Var3 = this.U3;
                if (bp9Var3 != null) {
                    bp9Var3.d();
                }
                this.T3 = true;
                int i19 = i15;
                boolean z5 = false;
                while (i19 <= i16) {
                    do9 Z4 = Z4(i14, i19);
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
                if (z5 && (bp9Var2 = this.U3) != null) {
                    bp9Var2.h();
                }
                kq9Var.w();
                if (z5) {
                    y4();
                }
            } else if (D3()) {
                int i21 = aq9Var.p0;
                do9 N2 = N2(i21);
                if (N2 != null && (y3 = g59.y(aq9Var.r0, aq9Var.u0, (length3 = N2.length()), 0)) < (w3 = g59.w(aq9Var.r0, aq9Var.u0, length3, 0))) {
                    if ((N2.c(y3, w3) & i) == 0) {
                        z4 = true;
                    } else {
                        z4 = false;
                    }
                    bp9 bp9Var4 = this.U3;
                    if (bp9Var4 != null) {
                        bp9Var4.d();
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
                    bp9 bp9Var5 = this.U3;
                    if (bp9Var5 != null) {
                        bp9Var5.h();
                    }
                    kq9Var.w();
                    y4();
                }
            } else if (B3()) {
                int i22 = aq9Var.p0;
                do9 x2 = x2(i22);
                if (x2 != null && (y2 = g59.y(aq9Var.r0, aq9Var.u0, (length2 = x2.length()), 0)) < (w2 = g59.w(aq9Var.r0, aq9Var.u0, length2, 0))) {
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
                    bp9 bp9Var6 = this.U3;
                    if (bp9Var6 != null) {
                        bp9Var6.d();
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
                    bp9 bp9Var7 = this.U3;
                    if (bp9Var7 != null) {
                        bp9Var7.h();
                    }
                    kq9Var.w();
                    y4();
                }
            } else {
                boolean L3 = L3();
                int i23 = aq9Var.p0;
                if (L3) {
                    do9 t4 = t4(i23);
                    if (t4 != null && (y = g59.y(aq9Var.r0, aq9Var.u0, (length = t4.length()), 0)) < (w = g59.w(aq9Var.r0, aq9Var.u0, length, 0))) {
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
                        bp9 bp9Var8 = this.U3;
                        if (bp9Var8 != null) {
                            bp9Var8.d();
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
                        bp9 bp9Var9 = this.U3;
                        if (bp9Var9 != null) {
                            bp9Var9.h();
                        }
                        kq9Var.w();
                        y4();
                        return;
                    }
                    return;
                }
                int i24 = aq9Var.s0;
                int i25 = aq9Var.r0;
                int i26 = aq9Var.u0;
                if (i23 >= 0 && i24 >= 0 && i24 >= i23 && i24 < this.A4.size()) {
                    int i27 = i;
                    boolean O3 = O3(i27, i23, i25, i24, i26);
                    boolean z6 = !O3;
                    if (!O3) {
                        i2 = B2(i27);
                    } else {
                        i2 = 0;
                    }
                    bp9 bp9Var10 = this.U3;
                    if (bp9Var10 != null) {
                        bp9Var10.d();
                    }
                    this.T3 = true;
                    boolean z7 = false;
                    int i28 = i23;
                    while (i28 <= i24) {
                        nm0 J4 = J4(i28);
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
                                    hu9 z22 = z2(i28);
                                    if (z22 != null) {
                                        cr4 styleDelegate = z22.getStyleDelegate();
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
                                        SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder(hu9.z(J4.b));
                                        if (!O3 && i2 != 0) {
                                            i3 = i2;
                                            i6 = max3;
                                            ju9.o(spannableStringBuilder2, i6, max4, i3, false, null);
                                            spannableStringBuilder = spannableStringBuilder2;
                                        } else {
                                            i3 = i2;
                                            spannableStringBuilder = spannableStringBuilder2;
                                            i6 = max3;
                                        }
                                        ju9.o(spannableStringBuilder, i6, max4, i27, z6, null);
                                        hu9.b(J4.b, spannableStringBuilder);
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
                    if (z8 && (bp9Var = this.U3) != null) {
                        bp9Var.h();
                    }
                    kq9Var.w();
                    if (z8) {
                        y4();
                    }
                }
            }
        }
    }

    public final void h5(nm0 nm0Var, TL_iv.PageBlock pageBlock) {
        if (nm0Var == null) {
            nm0Var = j5();
        }
        nm0 nm0Var2 = nm0Var;
        if (nm0Var2 == null) {
            return;
        }
        g5(nm0Var2, pageBlock, nm0Var2.c, nm0Var2.d, nm0Var2.e, nm0Var2.f);
    }

    public final void i2(Uri uri) {
        boolean contains;
        if (uri != null) {
            nm0 nm0Var = this.m4;
            String str = null;
            this.m4 = null;
            Context context = getContext();
            if (context == null) {
                return;
            }
            try {
                str = context.getContentResolver().getType(uri);
            } catch (Exception e) {
                tg4.g(e, true);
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
            Utilities.e.b(new ca5(this, uri, z, str2, i, nm0Var));
        }
    }

    public final void i3(nm0 nm0Var) {
        View L1 = L1(nm0Var);
        if (L1 instanceof hu9) {
            ((hu9) L1).A();
        } else if (L1 instanceof rn9) {
            ((rn9) L1).d.P();
        }
    }

    public final void i4(android.view.View r11) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.mq9.i4(android.view.View):void");
    }

    public final void i5(nm0 nm0Var, int i) {
        int i2;
        boolean z;
        boolean z2;
        if (nm0Var == null) {
            nm0Var = j5();
        }
        nm0 nm0Var2 = nm0Var;
        if (nm0Var2 == null) {
            return;
        }
        if (i == 0) {
            g5(nm0Var2, nm0Var2.b, 0, 0, false, false);
            return;
        }
        int max = Math.max(1, nm0Var2.c);
        if (i == 2) {
            i2 = Math.max(1, nm0Var2.d);
        } else {
            i2 = 0;
        }
        if (i == 3) {
            z = true;
        } else {
            z = false;
        }
        TL_iv.PageBlock pageBlock = nm0Var2.b;
        if (!(pageBlock instanceof TL_iv.pageBlockParagraph)) {
            pageBlock = new TL_iv.pageBlockParagraph();
        }
        if (z && nm0Var2.f) {
            z2 = true;
        } else {
            z2 = false;
        }
        g5(nm0Var2, pageBlock, max, i2, z, z2);
    }

    public final void j2(uu6 uu6Var) {
        TL_iv.PageBlock pageblockvideo;
        mq9 mq9Var;
        String str = uu6Var.h;
        if (str == null) {
            str = uu6Var.I;
        }
        String str2 = str;
        if (TextUtils.isEmpty(str2)) {
            return;
        }
        bp9 bp9Var = this.U3;
        if (bp9Var != null) {
            bp9Var.d();
        }
        boolean c = lr9.c(uu6Var);
        if (!uu6Var.b && !c) {
            pageblockvideo = new TL_iv.pageBlockPhoto();
        } else {
            pageblockvideo = new TL_iv.pageBlockVideo();
        }
        nm0 nm0Var = new nm0(pageblockvideo, 0, 0);
        nm0Var.g = Z3(uu6Var, str2);
        z3(nm0Var);
        v67 v67Var = nm0Var.g;
        if (c) {
            W4(nm0Var, v67Var, uu6Var);
            mq9Var = this;
        } else {
            mq9Var = this;
            mq9Var.X4(nm0Var, v67Var, str2, uu6Var.b, uu6Var.F, uu6Var.G, uu6Var.E);
        }
        bp9 bp9Var2 = mq9Var.U3;
        if (bp9Var2 != null) {
            bp9Var2.h();
        }
        mq9Var.s3.onContentChanged();
    }

    public final void j3(nm0 nm0Var) {
        View L1 = L1(nm0Var);
        if (L1 instanceof hu9) {
            hu9 hu9Var = (hu9) L1;
            hu9Var.A();
            do9 editText = hu9Var.getEditText();
            editText.setSelection(editText.length());
        } else if (L1 instanceof rn9) {
            rn9 rn9Var = (rn9) L1;
            rn9Var.d.P();
            do9 editText2 = rn9Var.getEditText();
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
        do9 Z4;
        int length5;
        int y5;
        int w5;
        boolean Q3 = Q3();
        kq9 kq9Var = this.s3;
        aq9 aq9Var = this.y3;
        if (Q3) {
            int i = aq9Var.p0;
            int i2 = aq9Var.q0;
            if (i2 == aq9Var.t0 && (Z4 = Z4(i, i2)) != null && (y5 = g59.y(aq9Var.r0, aq9Var.u0, (length5 = Z4.length()), 0)) < (w5 = g59.w(aq9Var.r0, aq9Var.u0, length5, 0))) {
                boolean h = ju9.h(Z4.getText(), y5, w5);
                bp9 bp9Var = this.U3;
                if (h) {
                    if (bp9Var != null) {
                        bp9Var.d();
                    }
                    ju9.n(Z4.getText(), y5, w5);
                    Z4.f();
                    p4(i, i2);
                    bp9 bp9Var2 = this.U3;
                    if (bp9Var2 != null) {
                        bp9Var2.h();
                    }
                    kq9Var.w();
                    y4();
                    return;
                }
                if (bp9Var != null) {
                    bp9Var.d();
                }
                if (ju9.g(Z4.getText(), y5, w5)) {
                    ju9.m(Z4.getText(), y5, w5);
                    Z4.f();
                    p4(i, i2);
                    bp9 bp9Var3 = this.U3;
                    if (bp9Var3 != null) {
                        bp9Var3.h();
                    }
                    y4();
                }
                Z4.Y1 = y5;
                Z4.Z1 = w5;
                t3(false);
                P4(Z4);
            }
        } else if (D3()) {
            int i3 = aq9Var.p0;
            do9 N2 = N2(i3);
            if (N2 != null && (y4 = g59.y(aq9Var.r0, aq9Var.u0, (length4 = N2.length()), 0)) < (w4 = g59.w(aq9Var.r0, aq9Var.u0, length4, 0))) {
                boolean h2 = ju9.h(N2.getText(), y4, w4);
                bp9 bp9Var4 = this.U3;
                if (h2) {
                    if (bp9Var4 != null) {
                        bp9Var4.d();
                    }
                    ju9.n(N2.getText(), y4, w4);
                    N2.f();
                    n4(i3);
                    bp9 bp9Var5 = this.U3;
                    if (bp9Var5 != null) {
                        bp9Var5.h();
                    }
                    kq9Var.w();
                    y4();
                    return;
                }
                if (bp9Var4 != null) {
                    bp9Var4.d();
                }
                if (ju9.g(N2.getText(), y4, w4)) {
                    ju9.m(N2.getText(), y4, w4);
                    N2.f();
                    n4(i3);
                    bp9 bp9Var6 = this.U3;
                    if (bp9Var6 != null) {
                        bp9Var6.h();
                    }
                    y4();
                }
                N2.Y1 = y4;
                N2.Z1 = w4;
                t3(false);
                P4(N2);
            }
        } else if (B3()) {
            int i4 = aq9Var.p0;
            do9 x2 = x2(i4);
            if (x2 != null && (y3 = g59.y(aq9Var.r0, aq9Var.u0, (length3 = x2.length()), 0)) < (w3 = g59.w(aq9Var.r0, aq9Var.u0, length3, 0))) {
                boolean h3 = ju9.h(x2.getText(), y3, w3);
                bp9 bp9Var7 = this.U3;
                if (h3) {
                    if (bp9Var7 != null) {
                        bp9Var7.d();
                    }
                    ju9.n(x2.getText(), y3, w3);
                    x2.f();
                    m4(i4);
                    bp9 bp9Var8 = this.U3;
                    if (bp9Var8 != null) {
                        bp9Var8.h();
                    }
                    kq9Var.w();
                    y4();
                    return;
                }
                if (bp9Var7 != null) {
                    bp9Var7.d();
                }
                if (ju9.g(x2.getText(), y3, w3)) {
                    ju9.m(x2.getText(), y3, w3);
                    x2.f();
                    m4(i4);
                    bp9 bp9Var9 = this.U3;
                    if (bp9Var9 != null) {
                        bp9Var9.h();
                    }
                    y4();
                }
                x2.Y1 = y3;
                x2.Z1 = w3;
                t3(false);
                P4(x2);
            }
        } else if (L3()) {
            int i5 = aq9Var.p0;
            do9 t4 = t4(i5);
            if (t4 != null && (y2 = g59.y(aq9Var.r0, aq9Var.u0, (length2 = t4.length()), 0)) < (w2 = g59.w(aq9Var.r0, aq9Var.u0, length2, 0))) {
                boolean h4 = ju9.h(t4.getText(), y2, w2);
                bp9 bp9Var10 = this.U3;
                if (h4) {
                    if (bp9Var10 != null) {
                        bp9Var10.d();
                    }
                    ju9.n(t4.getText(), y2, w2);
                    t4.f();
                    o4(i5);
                    bp9 bp9Var11 = this.U3;
                    if (bp9Var11 != null) {
                        bp9Var11.h();
                    }
                    kq9Var.w();
                    y4();
                    return;
                }
                if (bp9Var10 != null) {
                    bp9Var10.d();
                }
                if (ju9.g(t4.getText(), y2, w2)) {
                    ju9.m(t4.getText(), y2, w2);
                    t4.f();
                    o4(i5);
                    bp9 bp9Var12 = this.U3;
                    if (bp9Var12 != null) {
                        bp9Var12.h();
                    }
                    y4();
                }
                t4.Y1 = y2;
                t4.Z1 = w2;
                t3(false);
                P4(t4);
            }
        } else {
            hu9 R4 = R4();
            if (R4 == null || (y = g59.y(aq9Var.r0, aq9Var.u0, (length = R4.getEditText().length()), 0)) >= (w = g59.w(aq9Var.r0, aq9Var.u0, length, 0))) {
                return;
            }
            boolean h5 = ju9.h(R4.getEditText().getText(), y, w);
            bp9 bp9Var13 = this.U3;
            if (h5) {
                if (bp9Var13 != null) {
                    bp9Var13.d();
                }
                ju9.n(R4.getEditText().getText(), y, w);
                R4.getEditText().f();
                R4.w();
                bp9 bp9Var14 = this.U3;
                if (bp9Var14 != null) {
                    bp9Var14.h();
                }
                kq9Var.w();
                y4();
                return;
            }
            if (bp9Var13 != null) {
                bp9Var13.d();
            }
            if (ju9.g(R4.getEditText().getText(), y, w)) {
                ju9.m(R4.getEditText().getText(), y, w);
                R4.getEditText().f();
                R4.w();
                bp9 bp9Var15 = this.U3;
                if (bp9Var15 != null) {
                    bp9Var15.h();
                }
                y4();
            }
            do9 editText = R4.getEditText();
            editText.Y1 = y;
            editText.Z1 = w;
            t3(false);
            P4(R4.getEditText());
        }
    }

    public final nm0 j5() {
        aq9 aq9Var;
        int i;
        nm0 V2 = V2();
        if (V2 == null && (aq9Var = this.y3) != null && aq9Var.w() && (i = aq9Var.p0) == aq9Var.s0) {
            return J4(i);
        }
        return V2;
    }

    public final void k2(ut9 ut9Var) {
        ut9 ut9Var2 = this.t4;
        if (ut9Var2 != null && ut9Var2 != ut9Var) {
            LinkedHashSet linkedHashSet = ut9Var2.L;
            if (!linkedHashSet.isEmpty()) {
                linkedHashSet.clear();
                ut9Var2.w.invalidate();
                ut9Var2.v();
            }
        }
        this.t4 = ut9Var;
        this.N3 = false;
        this.w4 = -1;
        this.v4 = -1;
        ut9Var.setCellSelectionListener(this.x4);
        aq9 aq9Var = this.y3;
        if (aq9Var != null && aq9Var.w()) {
            aq9Var.e(false);
        }
        setEditTextsLocked(true);
    }

    public final void k3(nm0 nm0Var) {
        View L1 = L1(nm0Var);
        if (L1 instanceof hu9) {
            hu9 hu9Var = (hu9) L1;
            hu9Var.A();
            hu9Var.getEditText().setSelection(0);
        } else if (L1 instanceof rn9) {
            rn9 rn9Var = (rn9) L1;
            rn9Var.d.P();
            rn9Var.getEditText().setSelection(0);
        }
    }

    public final void k4() {
        do9 editText;
        Runnable ep9Var;
        int length;
        final int y;
        final int w;
        aq9 aq9Var = this.y3;
        if (aq9Var != null && aq9Var.w()) {
            if (Q3()) {
                int i = aq9Var.p0;
                int i2 = aq9Var.q0;
                if (i2 == aq9Var.t0) {
                    editText = Z4(i, i2);
                    ep9Var = new lp9(this, i, i2, (byte) 1);
                } else {
                    return;
                }
            } else if (D3()) {
                int i3 = aq9Var.p0;
                editText = N2(i3);
                ep9Var = new dp9(this, i3, (byte) 0);
            } else if (B3()) {
                int i4 = aq9Var.p0;
                editText = x2(i4);
                ep9Var = new dp9(this, i4, (byte) 1);
            } else if (L3()) {
                int i5 = aq9Var.p0;
                editText = t4(i5);
                ep9Var = new dp9(this, i5, (byte) 2);
            } else {
                hu9 R4 = R4();
                if (R4 != null) {
                    editText = R4.getEditText();
                    ep9Var = new ep9(R4, (byte) 0);
                } else {
                    return;
                }
            }
            final do9 do9Var = editText;
            final Runnable runnable = ep9Var;
            if (do9Var != null && (y = g59.y(aq9Var.r0, aq9Var.u0, (length = do9Var.length()), 0)) <= (w = g59.w(aq9Var.r0, aq9Var.u0, length, 0))) {
                Editable text = do9Var.getText();
                int i6 = hs6.h;
                String str = null;
                if (text != null) {
                    hs6[] hs6VarArr = (hs6[]) text.getSpans(y, w, hs6.class);
                    if (hs6VarArr.length > 0) {
                        str = hs6VarArr[0].a;
                    }
                }
                if (str == null) {
                    str = do9Var.getText().subSequence(y, w).toString();
                }
                final float M = nm.M(fna.S0 + 4);
                int i7 = aje.A6;
                wie wieVar = this.r3;
                final int u0 = aje.u0(i7, wieVar);
                h92.p0(getContext(), str, new d8f() {
                    @Override
                    public final void a(Object obj) {
                        hs6 a;
                        String str2 = (String) obj;
                        mq9 mq9Var = mq9.this;
                        mq9Var.getClass();
                        if (TextUtils.isEmpty(str2) || (a = hs6.a(str2, u0, M)) == null) {
                            return;
                        }
                        bp9 bp9Var = mq9Var.U3;
                        if (bp9Var != null) {
                            bp9Var.d();
                        }
                        aq9 aq9Var2 = mq9Var.y3;
                        if (aq9Var2 != null) {
                            aq9Var2.e(false);
                        }
                        do9 do9Var2 = do9Var;
                        do9Var2.setLocked(false);
                        SpannableString spannableString = new SpannableString(" ");
                        spannableString.setSpan(a, 0, 1, 33);
                        Editable text2 = do9Var2.getText();
                        int max = Math.max(0, Math.min(y, text2.length()));
                        text2.replace(max, Math.max(max, Math.min(w, text2.length())), spannableString);
                        runnable.run();
                        bp9 bp9Var2 = mq9Var.U3;
                        if (bp9Var2 != null) {
                            bp9Var2.h();
                        }
                        mq9Var.s3.onContentChanged();
                        int min = Math.min(max + 1, do9Var2.length());
                        do9Var2.P();
                        mq9Var.post(new pp9(do9Var2, min, (byte) 3));
                    }
                }, wieVar);
            }
        }
    }

    public final void k5(float f, float f2) {
        qhc o;
        ut9 ut9Var = this.t4;
        if (this.M3 && ut9Var != null && this.I3 == ut9Var && (o = ut9Var.o((int) ((f - ut9Var.getLeft()) - getLeft()), (int) ((f2 - ut9Var.getTop()) - getTop()))) != null && o != this.P3) {
            this.P3 = o;
            ut9Var.y(this.O3, o);
        }
    }

    public final dq9 l2() {
        int i;
        int i2;
        aq9 aq9Var = this.y3;
        if (aq9Var != null && aq9Var.w() && !L3()) {
            nm0 J4 = J4(aq9Var.p0);
            ArrayList arrayList = this.w3;
            int indexOf = arrayList.indexOf(J4);
            int indexOf2 = arrayList.indexOf(J4(aq9Var.s0));
            if (indexOf >= 0 && indexOf2 >= 0) {
                if (indexOf > indexOf2) {
                    i2 = indexOf;
                    i = indexOf2;
                } else {
                    i = indexOf;
                    i2 = indexOf2;
                }
                for (int i3 = i; i3 <= i2; i3++) {
                    nm0 nm0Var = (nm0) arrayList.get(i3);
                    if (nm0Var.i || C3(nm0Var)) {
                        return null;
                    }
                }
                return new dq9(this, i, i2, aq9Var.r0, aq9Var.u0);
            }
            return null;
        }
        return null;
    }

    public final void l4() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.mq9.l4():void");
    }

    public final void l5() {
        hu9 hu9Var;
        nm0 nm0Var;
        eu9 eu9Var;
        tf9 itemAnimator = getItemAnimator();
        setItemAnimator(null);
        this.j3.O(true);
        for (int i = 0; i < getChildCount(); i++) {
            View childAt = getChildAt(i);
            if ((childAt instanceof hu9) && (nm0Var = (hu9Var = (hu9) childAt).y) != null && (eu9Var = hu9Var.H) != null) {
                hu9Var.d(nm0Var, eu9Var, hu9Var.I);
            }
        }
        post(new jp9(this, itemAnimator, (byte) 0));
    }

    public final int m2(int i) {
        do9 N2 = N2(i);
        if (N2 != null) {
            return N2.length();
        }
        hu9 z2 = z2(i);
        if (z2 != null) {
            return z2.getEditText().length();
        }
        nm0 J4 = J4(i);
        if (J4 == null) {
            return 0;
        }
        return hu9.y(J4.b).length();
    }

    public final boolean m3(android.view.KeyEvent r27) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.mq9.m3(android.view.KeyEvent):boolean");
    }

    public final void m4(int i) {
        View L4 = L4(i);
        if (L4 instanceof kn9) {
            ((kn9) L4).b();
        }
    }

    public final void m5(nm0 nm0Var, String str) {
        nm0 nm0Var2;
        if (nm0Var != null) {
            TL_iv.PageBlock pageBlock = nm0Var.b;
            if (pageBlock instanceof TL_iv.pageBlockPreformatted) {
                TL_iv.pageBlockPreformatted pageblockpreformatted = (TL_iv.pageBlockPreformatted) pageBlock;
                if (!TextUtils.equals(pageblockpreformatted.language, str)) {
                    bp9 bp9Var = this.U3;
                    if (bp9Var != null) {
                        bp9Var.d();
                    }
                    pageblockpreformatted.language = str;
                    hu9 z2 = z2(this.w3.indexOf(nm0Var));
                    if (z2 != null && (nm0Var2 = z2.y) != null) {
                        z2.J(nm0Var2.b, true);
                        z2.L = null;
                        z2.B();
                    }
                    bp9 bp9Var2 = this.U3;
                    if (bp9Var2 != null) {
                        bp9Var2.h();
                    }
                }
            }
        }
    }

    public final ylc n2() {
        if (p3()) {
            ArrayList<TL_iv.PageBlock> e3 = e3();
            if (e3.isEmpty()) {
                return null;
            }
            ylc ylcVar = new ylc();
            ylcVar.blocks = e3;
            ylcVar.photos = G2();
            ylcVar.documents = D2();
            return ylcVar;
        }
        return null;
    }

    public final boolean n3(android.view.MotionEvent r14) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.mq9.n3(android.view.MotionEvent):boolean");
    }

    public final void n4(int i) {
        nm0 J4 = J4(i);
        do9 N2 = N2(i);
        if (C3(J4) && N2 != null) {
            ((TL_iv.pageBlockDetails) J4.b).title = ju9.f(N2.getText());
        }
    }

    public final TL_iv.PageBlock o2(int i, int i2, int i3, int i4, boolean z, int[] iArr) {
        TL_iv.pageBlockList pageblocklist;
        TL_iv.pageBlockOrderedList pageblockorderedlist;
        int i5;
        TL_iv.RichText richText;
        int i6;
        nm0 nm0Var;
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
            mq9 mq9Var = this;
            ArrayList arrayList2 = mq9Var.w3;
            nm0 nm0Var2 = (nm0) arrayList2.get(i9);
            if (nm0Var2.k.size() > i8 || (i5 = nm0Var2.c) < i2) {
                break;
            }
            if (i5 == i2) {
                if (nm0Var2.d > 0) {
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
            boolean J3 = J3(nm0Var2.b);
            if (!J3) {
                TL_iv.PageBlock pageBlock = nm0Var2.b;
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
                O2(nm0Var2, arrayList3);
            }
            while (i11 < i7) {
                nm0 nm0Var3 = (nm0) arrayList2.get(i11);
                if (nm0Var3.k.size() > i8) {
                    break;
                }
                nm0Var = nm0Var2;
                int i12 = nm0Var3.c;
                if (i12 >= i2) {
                    if (i12 == i2) {
                        if (J3(nm0Var3.b)) {
                            O2(nm0Var3, arrayList3);
                            i11++;
                            nm0Var2 = nm0Var;
                        }
                    } else {
                        if (nm0Var3.d > 0) {
                            richText2 = richText;
                            z2 = true;
                        } else {
                            richText2 = richText;
                            z2 = false;
                        }
                        ArrayList arrayList4 = arrayList3;
                        int[] iArr2 = {i11};
                        mq9 mq9Var2 = mq9Var;
                        i6 = i11;
                        arrayList = arrayList4;
                        TL_iv.PageBlock o2 = mq9Var2.o2(i6, i12, i7, i8, z2, iArr2);
                        if (o2 != null) {
                            arrayList.add(o2);
                        }
                        i11 = iArr2[0];
                        if (i11 <= i6) {
                            break;
                        }
                        mq9Var = this;
                        i7 = i3;
                        i8 = i4;
                        richText = richText2;
                        nm0Var2 = nm0Var;
                        arrayList3 = arrayList;
                    }
                }
                i6 = i11;
                break;
            }
            i6 = i11;
            nm0Var = nm0Var2;
            richText2 = richText;
            arrayList = arrayList3;
            if (!J3 && arrayList.isEmpty()) {
                if (z) {
                    ?? tLObject = new TLObject();
                    tLObject.num = mq1.o(i10, ".");
                    tLObject.text = richText2;
                    tLObject.checkbox = nm0Var.e;
                    tLObject.checked = nm0Var.f;
                    pageblockorderedlist.items.add(tLObject);
                } else {
                    ?? tLObject2 = new TLObject();
                    tLObject2.text = richText2;
                    tLObject2.checkbox = nm0Var.e;
                    tLObject2.checked = nm0Var.f;
                    pageblocklist.items.add(tLObject2);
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
                        nhc nhcVar = new nhc();
                        nhcVar.num = mq1.o(i10, ".");
                        nhcVar.blocks = arrayList5;
                        nhcVar.checkbox = nm0Var.e;
                        nhcVar.checked = nm0Var.f;
                        pageblockorderedlist.items.add(nhcVar);
                    } else {
                        ihc ihcVar = new ihc();
                        ihcVar.blocks = arrayList5;
                        ihcVar.checkbox = nm0Var.e;
                        ihcVar.checked = nm0Var.f;
                        pageblocklist.items.add(ihcVar);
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

    public final boolean o3(defpackage.ut9 r9, int r10, int r11) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.mq9.o3(ut9, int, int):boolean");
    }

    public final void o4(int i) {
        View L4 = L4(i);
        if (L4 instanceof hu9) {
            ((hu9) L4).v();
        }
    }

    public final void o5(java.lang.CharSequence r19) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.mq9.o5(java.lang.CharSequence):void");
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
                int M = (nm.M(8.0f) + I.getBottom()) - (i5 - getPaddingBottom());
                if (M > 0) {
                    post(new dp9(this, M, (byte) 3));
                }
            }
        }
        this.V3 = i5;
    }

    public final boolean p2() {
        do9 editText;
        int length;
        int y;
        int w;
        Editable text;
        ar9[] ar9VarArr;
        aq9 aq9Var = this.y3;
        if (aq9Var != null && aq9Var.w() && aq9Var.p0 == aq9Var.s0) {
            if (Q3()) {
                int i = aq9Var.p0;
                int i2 = aq9Var.q0;
                if (i2 == aq9Var.t0) {
                    editText = Z4(i, i2);
                    if (editText != null && (y = g59.y(aq9Var.r0, aq9Var.u0, (length = editText.length()), 0)) < (w = g59.w(aq9Var.r0, aq9Var.u0, length, 0))) {
                        text = editText.getText();
                        if (text == null && y < w) {
                            for (ar9 ar9Var : (ar9[]) text.getSpans(y, w, ar9.class)) {
                                if (text.getSpanStart(ar9Var) >= w || text.getSpanEnd(ar9Var) <= y) {
                                }
                            }
                            return true;
                        }
                    }
                }
            } else {
                if (D3()) {
                    editText = N2(aq9Var.p0);
                } else if (B3()) {
                    editText = x2(aq9Var.p0);
                } else if (L3()) {
                    editText = t4(aq9Var.p0);
                } else {
                    hu9 R4 = R4();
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
        throw new UnsupportedOperationException("Method not decompiled: defpackage.mq9.p3():boolean");
    }

    public final void p4(int i, int i2) {
        xt9 m;
        View L4 = L4(i);
        if (L4 instanceof ut9) {
            ut9 ut9Var = (ut9) L4;
            if (i2 == 0) {
                ut9Var.w();
                return;
            }
            qhc g = ut9Var.g(i2);
            if (g != null && (m = ut9Var.getGrid().m(g)) != null) {
                hee.d(g, m.a.getText());
            }
        }
    }

    public final boolean q2() {
        int[] O4 = O4();
        if (O4 == null) {
            return r2(I2());
        }
        for (int i = O4[0]; i <= O4[1]; i++) {
            if (r2((nm0) this.w3.get(i))) {
                return true;
            }
        }
        return false;
    }

    public final boolean r2(nm0 nm0Var) {
        ArrayList arrayList;
        int indexOf;
        if (nm0Var != null && (indexOf = (arrayList = this.w3).indexOf(nm0Var)) >= 0 && indexOf >= 0 && indexOf < arrayList.size()) {
            nm0 nm0Var2 = (nm0) arrayList.get(indexOf);
            if (nm0Var2.c == 0) {
                TL_iv.PageBlock pageBlock = nm0Var2.b;
                if (!(pageBlock instanceof TL_iv.pageBlockParagraph) && !H3(pageBlock) && !(pageBlock instanceof TL_iv.pageBlockPreformatted) && !(pageBlock instanceof TL_iv.pageBlockFooter) && !s2(indexOf)) {
                    return false;
                }
            } else if (indexOf <= 0 || ((nm0) arrayList.get(indexOf - 1)).c < nm0Var2.c) {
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
            for (v67 v67Var : W3((nm0) arrayList.get(i))) {
                if (v67Var.a()) {
                    return true;
                }
            }
            i++;
        }
    }

    public final void r4(do9 do9Var) {
        if (do9Var == null) {
            return;
        }
        do9Var.g2 = this.u3;
        do9Var.setInlineButtonContext(this.q3);
        do9Var.setInlineButtonClickListener(new np9(this));
    }

    public final boolean s2(int i) {
        if (i > 0) {
            ArrayList arrayList = this.w3;
            if (i < arrayList.size() && J3(((nm0) arrayList.get(i)).b) && ((nm0) arrayList.get(i - 1)).c >= 1) {
                return true;
            }
            return false;
        }
        return false;
    }

    public final void s3() {
        for (int i = 0; i < getChildCount(); i++) {
            View childAt = getChildAt(i);
            if (childAt instanceof hu9) {
                hu9 hu9Var = (hu9) childAt;
                hu9Var.f.m();
                hu9Var.h.m();
            } else if (childAt instanceof ut9) {
                ut9 ut9Var = (ut9) childAt;
                wt9 wt9Var = ut9Var.w;
                ut9Var.r.m();
                for (int i2 = 0; i2 < wt9Var.getChildCount(); i2++) {
                    View childAt2 = wt9Var.getChildAt(i2);
                    if (childAt2 instanceof xt9) {
                        ((xt9) childAt2).a.m();
                    }
                }
            } else if (childAt instanceof kn9) {
                ((kn9) childAt).getCaptionEditText().m();
            } else if (childAt instanceof rn9) {
                ((rn9) childAt).getEditText().m();
            }
        }
    }

    public final int s4(int i) {
        Layout layout;
        View L4 = L4(i);
        if (!(L4 instanceof hu9) || (layout = ((hu9) L4).getEditText().getLayout()) == null) {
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

    public void setFileRefParentObject(xa7 xa7Var) {
        this.t3 = xa7Var;
    }

    public void setInitialText(CharSequence charSequence) {
        if (charSequence == null) {
            return;
        }
        this.Y3 = new ArrayList();
        ArrayList arrayList = this.w3;
        b3(arrayList, sr9.b(charSequence), this.x3);
        for (int size = arrayList.size(); size < arrayList.size(); size++) {
            this.Y3.add((nm0) arrayList.get(size));
        }
        this.j3.O(false);
    }

    public final boolean t2() {
        int[] O4 = O4();
        if (O4 == null) {
            return u2(I2());
        }
        for (int i = O4[0]; i <= O4[1]; i++) {
            if (u2((nm0) this.w3.get(i))) {
                return true;
            }
        }
        return false;
    }

    public final void t3(boolean z) {
        aq9 aq9Var = this.y3;
        if (aq9Var != null) {
            if (z) {
                aq9Var.e(false);
            } else {
                nm.r(aq9Var.m0);
                aq9Var.t();
            }
        }
        if (z) {
            a3();
        } else {
            s3();
        }
    }

    public final do9 t4(int i) {
        View L4 = L4(i);
        if (L4 instanceof hu9) {
            return ((hu9) L4).getAuthorEditText();
        }
        return null;
    }

    public final boolean u2(nm0 nm0Var) {
        ArrayList arrayList;
        int indexOf;
        if (nm0Var == null || (indexOf = (arrayList = this.w3).indexOf(nm0Var)) < 0 || nm0Var.c <= 0 || indexOf < 0 || indexOf >= arrayList.size() || ((nm0) arrayList.get(indexOf)).c <= 0) {
            return false;
        }
        return true;
    }

    public final boolean u3(int i) {
        if (((nm0) this.w3.get(i)).c + 1 <= gj7.w1(this.q3).r4.o0.f() - 6) {
            return true;
        }
        return false;
    }

    public final boolean v2() {
        bp9 bp9Var = this.U3;
        if (bp9Var != null) {
            if (bp9Var.e || !bp9Var.b.isEmpty()) {
                return true;
            }
            return false;
        }
        return false;
    }

    public final boolean v3(int i, boolean z, boolean z2) {
        boolean z3;
        nm0 nm0Var;
        int i2;
        int i3 = 0;
        if (i >= 0) {
            ArrayList arrayList = this.w3;
            if (i < arrayList.size()) {
                nm0 nm0Var2 = (nm0) arrayList.get(i);
                if (z) {
                    if (nm0Var2.c > 0) {
                        y2(i);
                        return true;
                    }
                } else if (nm0Var2.c == 0) {
                    TL_iv.PageBlock pageBlock = nm0Var2.b;
                    if (!(pageBlock instanceof TL_iv.pageBlockParagraph) && !H3(pageBlock) && !(pageBlock instanceof TL_iv.pageBlockPreformatted) && !(pageBlock instanceof TL_iv.pageBlockFooter)) {
                        z3 = false;
                    } else {
                        z3 = true;
                    }
                    if ((z3 || s2(i)) && u3(i)) {
                        if (i > 0) {
                            nm0Var = (nm0) arrayList.get(i - 1);
                        } else {
                            nm0Var = null;
                        }
                        if (z3) {
                            nm0Var2.c = 1;
                            if (nm0Var != null && nm0Var.d > 0) {
                                i3 = 1;
                            }
                            nm0Var2.d = i3;
                            return true;
                        }
                        nm0Var2.c = nm0Var.c;
                        if (nm0Var.d > 0) {
                            i2 = 1;
                        } else {
                            i2 = 0;
                        }
                        nm0Var2.d = i2;
                        nm0Var2.e = false;
                        nm0Var2.f = false;
                        return true;
                    }
                } else if ((z2 || (i != 0 && ((nm0) arrayList.get(i - 1)).c >= nm0Var2.c)) && u3(i)) {
                    nm0Var2.c++;
                    return true;
                }
            }
        }
        return false;
    }

    public final void w2(nm0 nm0Var, v67 v67Var) {
        kq9 kq9Var = this.s3;
        IdentityHashMap identityHashMap = this.l4;
        IdentityHashMap identityHashMap2 = this.k4;
        if (v67Var == null) {
            for (v67 v67Var2 : W3(nm0Var)) {
                qr9 qr9Var = (qr9) identityHashMap2.remove(v67Var2);
                if (qr9Var != null) {
                    qr9Var.b();
                }
                lr9 lr9Var = (lr9) identityHashMap.remove(v67Var2);
                if (lr9Var != null) {
                    lr9Var.a();
                }
            }
            ArrayList arrayList = this.w3;
            int indexOf = arrayList.indexOf(nm0Var);
            if (indexOf >= 0) {
                bp9 bp9Var = this.U3;
                if (bp9Var != null) {
                    bp9Var.d();
                }
                arrayList.remove(indexOf);
                this.j3.O(true);
                bp9 bp9Var2 = this.U3;
                if (bp9Var2 != null) {
                    bp9Var2.h();
                }
            }
            kq9Var.onContentChanged();
            return;
        }
        qr9 qr9Var2 = (qr9) identityHashMap2.remove(v67Var);
        if (qr9Var2 != null) {
            qr9Var2.b();
        }
        lr9 lr9Var2 = (lr9) identityHashMap.remove(v67Var);
        if (lr9Var2 != null) {
            lr9Var2.a();
        }
        bp9 bp9Var3 = this.U3;
        if (bp9Var3 != null) {
            bp9Var3.d();
        }
        A4(nm0Var, v67Var);
        bp9 bp9Var4 = this.U3;
        if (bp9Var4 != null) {
            bp9Var4.h();
        }
        kq9Var.onContentChanged();
    }

    public final void w3(boolean z) {
        nm0 I2;
        int[] O4 = O4();
        if (O4 != null) {
            int i = O4[0];
            int i2 = O4[1];
            if (i == i2) {
                I2 = (nm0) this.w3.get(i);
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
                bp9 bp9Var = this.U3;
                if (bp9Var != null) {
                    bp9Var.d();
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
                    nm0 nm0Var = (nm0) arrayList.get(i);
                    if (nm0Var.c >= 1 && (i == 0 || ((nm0) arrayList.get(i - 1)).c < nm0Var.c)) {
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
                    if (findFocus() instanceof do9) {
                        c2();
                    } else {
                        this.j3.O(false);
                    }
                    bp9 bp9Var2 = this.U3;
                    if (bp9Var2 != null) {
                        bp9Var2.h();
                    }
                }
                return z2;
            }
        }
        return false;
    }

    public final do9 x2(int i) {
        View L4 = L4(i);
        if (L4 instanceof kn9) {
            return ((kn9) L4).getCaptionEditText();
        }
        return null;
    }

    public final void x3(nm0 nm0Var, ArrayList arrayList, HashMap hashMap, ArrayList arrayList2) {
        ArrayList arrayList3 = nm0Var.k;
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
                nm0 nm0Var2 = new nm0(new TL_iv.pageBlockParagraph(), 0, 0);
                nm0Var2.t = longValue;
                for (int i3 = 0; i3 <= i2; i3++) {
                    nm0Var2.k.add((Long) arrayList3.get(i3));
                }
                int i4 = mt9.b;
                d3f M = d3f.M(mt9.class);
                M.H = nm0Var2;
                M.I = this.q4;
                arrayList2.add(M);
                this.A4.add(nm0Var2);
            }
        }
    }

    public final void x4(nm0 nm0Var) {
        View L1 = L1(nm0Var);
        if (L1 instanceof jr9) {
            jr9 jr9Var = (jr9) L1;
            ArrayList arrayList = jr9Var.H;
            if (jr9Var.a != null) {
                jr9Var.p();
                if (jr9Var.d0 >= arrayList.size()) {
                    jr9Var.d0 = Math.max(0, arrayList.size() - 1);
                }
                jr9Var.q(false);
                jr9Var.requestLayout();
                jr9Var.invalidate();
            }
        }
    }

    public final void y2(int i) {
        nm0 nm0Var;
        int i2;
        ArrayList arrayList = this.w3;
        nm0 nm0Var2 = (nm0) arrayList.get(i);
        int i3 = nm0Var2.c;
        if (i3 > 0) {
            int i4 = i3 - 1;
            nm0Var2.c = i4;
            if (i4 == 0) {
                nm0Var2.d = 0;
                nm0Var2.e = false;
                nm0Var2.f = false;
            }
            while (true) {
                i++;
                if (i < arrayList.size() && (i2 = (nm0Var = (nm0) arrayList.get(i)).c) > i3) {
                    nm0Var.c = i2 - 1;
                } else {
                    return;
                }
            }
        }
    }

    public final void y3() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.mq9.y3():void");
    }

    public final void y4() {
        post(new b92(this, (byte) 3));
    }

    public final hu9 z2(int i) {
        if (i < 0) {
            return null;
        }
        View m = this.i3.m(i);
        if (!(m instanceof hu9)) {
            return null;
        }
        return (hu9) m;
    }

    public final void z3(defpackage.nm0 r12) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.mq9.z3(nm0):void");
    }

    public final void z4(int i) {
        ArrayList arrayList = this.w3;
        int min = Math.min(arrayList.size() - 1, i + 1);
        for (int max = Math.max(0, i - 1); max <= min; max++) {
            nm0 nm0Var = (nm0) arrayList.get(max);
            if (nm0Var.c > 0) {
                View L1 = L1(nm0Var);
                if (L1 instanceof hu9) {
                    ((hu9) L1).F();
                }
            }
        }
    }
}
