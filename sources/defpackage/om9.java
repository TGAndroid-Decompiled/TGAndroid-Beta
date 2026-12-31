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
import org.telegram.tgnet.tl.TL_keyboard;
public final class om9 extends pgf {
    public static final ArrayList D4 = new ArrayList();
    public int A3;
    public final ArrayList A4;
    public int B3;
    public pf9 B4;
    public int C3;
    public int C4;
    public boolean D3;
    public float E3;
    public float F3;
    public float G3;
    public float H3;
    public View I3;
    public v72 J3;
    public boolean K3;
    public boolean L3;
    public boolean M3;
    public boolean N3;
    public kmc O3;
    public kmc P3;
    public long Q3;
    public float R3;
    public float S3;
    public boolean T3;
    public dl9 U3;
    public int V3;
    public gk9 W3;
    public final x72 X3;
    public ArrayList Y3;
    public int Z3;
    public int a4;
    public int b4;
    public boolean c4;
    public hm0 d4;
    public boolean e4;
    public final gm9 f4;
    public final ol9 g4;
    public final hm9 h4;
    public final im9 i4;
    public final jm9 j4;
    public final IdentityHashMap k4;
    public final IdentityHashMap l4;
    public hm0 m4;
    public hm0 n4;
    public final km9 o4;
    public final ul9 p4;
    public final int q3;
    public final vl9 q4;
    public final wue r3;
    public final wl9 r4;
    public final mm9 s3;
    public final xl9 s4;
    public z77 t3;
    public tp9 t4;
    public boolean u3;
    public wx5 u4;
    public trc v3;
    public int v4;
    public final ArrayList w3;
    public int w4;
    public final HashMap x3;
    public final pl9 x4;
    public final cm9 y3;
    public final yl9 y4;
    public final lte z3;
    public final g88 z4;

    public om9(Context context, int i, wue wueVar, mm9 mm9Var) {
        super(context, i, 0, false, new un8(r2, (byte) 14), new s09(r2, (byte) 13), null, wueVar);
        this.u3 = true;
        this.w3 = new ArrayList();
        this.x3 = new HashMap();
        this.A3 = -1;
        this.B3 = -1;
        this.C3 = 0;
        this.X3 = new x72(this, (byte) 3);
        this.c4 = true;
        this.f4 = new gm9(this);
        this.g4 = new ol9(this);
        this.h4 = new hm9(this);
        this.i4 = new im9(this);
        this.j4 = new jm9(this);
        this.k4 = new IdentityHashMap();
        this.l4 = new IdentityHashMap();
        this.o4 = new km9(this);
        this.p4 = new ul9(this);
        this.q4 = new vl9(this);
        this.r4 = new wl9(this);
        this.s4 = new xl9(this);
        this.v4 = -1;
        this.w4 = -1;
        this.x4 = new pl9(this);
        this.y4 = new yl9(this);
        g88 g88Var = new g88(this, (byte) 16);
        this.z4 = g88Var;
        this.A4 = new ArrayList();
        this.C4 = -1;
        om9[] om9VarArr = {this};
        this.q3 = i;
        this.r3 = wueVar;
        this.s3 = mm9Var;
        this.j3.r = false;
        setClipToPadding(false);
        setClipChildren(false);
        N1(new un8(this, (byte) 15), false);
        setReorderLongPressEnabled(false);
        I1(true);
        cm9 cm9Var = new cm9(this, mm9Var);
        this.y3 = cm9Var;
        cm9Var.Q(this);
        cm9Var.z0 = this.i3;
        lte m = cm9Var.m(context);
        this.z3 = m;
        pm.F2(m);
        cm9Var.D = new em9(this, mm9Var);
        l(new ak1(this, mm9Var, (byte) 13));
        this.U3 = new dl9(g88Var);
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

    public static boolean C3(hm0 hm0Var) {
        if (hm0Var != null && (hm0Var.b instanceof mkc)) {
            return true;
        }
        return false;
    }

    public static boolean E3(wjc wjcVar) {
        if ((wjcVar instanceof dkc) || (wjcVar instanceof ekc) || (wjcVar instanceof mlc) || J3(wjcVar) || (wjcVar instanceof mkc) || !cq9.y(wjcVar).isEmpty()) {
            return false;
        }
        return true;
    }

    public static boolean F3(wjc wjcVar) {
        if (!J3(wjcVar) && !(wjcVar instanceof mkc)) {
            return true;
        }
        return false;
    }

    public static boolean G3(wjc wjcVar) {
        if (!(wjcVar instanceof jkc) && !(wjcVar instanceof olc)) {
            return false;
        }
        return true;
    }

    public static boolean H3(wjc wjcVar) {
        if (!(wjcVar instanceof wkc) && !(wjcVar instanceof xkc) && !(wjcVar instanceof ykc) && !(wjcVar instanceof zkc) && !(wjcVar instanceof alc) && !(wjcVar instanceof blc)) {
            return false;
        }
        return true;
    }

    public static boolean I3(wjc wjcVar) {
        if (!(wjcVar instanceof jlc) && !(wjcVar instanceof wlc) && !G3(wjcVar)) {
            return false;
        }
        return true;
    }

    public static boolean J3(wjc wjcVar) {
        if (!(wjcVar instanceof nkc) && !(wjcVar instanceof jlc) && !(wjcVar instanceof wlc) && !(wjcVar instanceof jkc) && !(wjcVar instanceof olc) && !(wjcVar instanceof zjc) && !(wjcVar instanceof okc) && !(wjcVar instanceof flc) && !(wjcVar instanceof elc) && !(wjcVar instanceof slc) && !(wjcVar instanceof hkc) && !(wjcVar instanceof dlc) && !(wjcVar instanceof glc)) {
            return false;
        }
        return true;
    }

    public static boolean K3(hm0 hm0Var) {
        if (hm0Var != null && !hm0Var.i && !C3(hm0Var) && (hm0Var.b instanceof ilc) && hm0Var.c == 0 && hm0Var.d == 0 && !hm0Var.e && hm0Var.k.isEmpty()) {
            return true;
        }
        return false;
    }

    public static void O2(hm0 hm0Var, ArrayList arrayList) {
        int i;
        int i2;
        TLRPC.Document document;
        jkc jkcVar;
        long j;
        wjc wjcVar = hm0Var.b;
        if (wjcVar instanceof nkc) {
            arrayList.add(wjcVar);
        } else if (wjcVar instanceof jlc) {
            f47 f47Var = hm0Var.g;
            if (f47Var != null && f47Var.b()) {
                wjc wjcVar2 = hm0Var.b;
                if (((jlc) wjcVar2).photo_id != 0) {
                    if (wjcVar2.caption == null) {
                        wjcVar2.caption = new TLObject();
                        hm0Var.b.caption.text = new urc();
                        hm0Var.b.caption.credit = new urc();
                    }
                    arrayList.add(hm0Var.b);
                }
            }
        } else if (wjcVar instanceof wlc) {
            f47 f47Var2 = hm0Var.g;
            if (f47Var2 != null && f47Var2.b()) {
                wjc wjcVar3 = hm0Var.b;
                if (((wlc) wjcVar3).video_id != 0) {
                    if (wjcVar3.caption == null) {
                        wjcVar3.caption = new TLObject();
                        hm0Var.b.caption.text = new urc();
                        hm0Var.b.caption.credit = new urc();
                    }
                    arrayList.add(hm0Var.b);
                }
            }
        } else {
            boolean G3 = G3(wjcVar);
            wjc wjcVar4 = hm0Var.b;
            if (G3) {
                ArrayList l3 = l3(wjcVar4);
                List W3 = W3(hm0Var);
                ArrayList<wjc> arrayList2 = new ArrayList<>();
                for (int i3 = 0; l3 != null && i3 < l3.size() && i3 < W3.size(); i3++) {
                    wjc wjcVar5 = (wjc) l3.get(i3);
                    if (((f47) W3.get(i3)).b()) {
                        if (wjcVar5 instanceof jlc) {
                            j = ((jlc) wjcVar5).photo_id;
                        } else if (wjcVar5 instanceof wlc) {
                            j = ((wlc) wjcVar5).video_id;
                        } else {
                            j = 0;
                        }
                        if (j != 0) {
                            gk4.p(wjcVar5);
                            arrayList2.add(wjcVar5);
                        }
                    }
                }
                if (arrayList2.size() >= 2) {
                    if (hm0Var.b instanceof olc) {
                        olc olcVar = new olc();
                        olcVar.items = arrayList2;
                        olcVar.caption = hm0Var.b.caption;
                        jkcVar = olcVar;
                    } else {
                        jkc jkcVar2 = new jkc();
                        jkcVar2.items = arrayList2;
                        jkcVar2.caption = hm0Var.b.caption;
                        jkcVar = jkcVar2;
                    }
                    gk4.p(jkcVar);
                    arrayList.add(jkcVar);
                } else if (arrayList2.size() == 1) {
                    arrayList.add(arrayList2.get(0));
                }
            } else if (wjcVar4 instanceof zjc) {
                f47 f47Var3 = hm0Var.g;
                if (f47Var3 != null && f47Var3.b()) {
                    wjc wjcVar6 = hm0Var.b;
                    if (((zjc) wjcVar6).audio_id != 0) {
                        if (wjcVar6.caption == null) {
                            wjcVar6.caption = new TLObject();
                            hm0Var.b.caption.text = new urc();
                            hm0Var.b.caption.credit = new urc();
                        }
                        arrayList.add(hm0Var.b);
                    }
                }
            } else if (wjcVar4 instanceof okc) {
                f47 f47Var4 = hm0Var.g;
                if (f47Var4 != null && (document = f47Var4.h) != null) {
                    ((okc) wjcVar4).document_id = document.id;
                }
                if (f47Var4 != null && f47Var4.b()) {
                    wjc wjcVar7 = hm0Var.b;
                    if (((okc) wjcVar7).document_id != 0) {
                        gk4.p(wjcVar7);
                        arrayList.add(hm0Var.b);
                    }
                }
            } else if (wjcVar4 instanceof elc) {
                elc elcVar = (elc) wjcVar4;
                int i4 = fn9.Q;
                if (elcVar.geo instanceof nyb) {
                    if (elcVar.caption == null) {
                        ?? tLObject = new TLObject();
                        elcVar.caption = tLObject;
                        tLObject.text = new urc();
                        elcVar.caption.credit = new urc();
                    }
                    arrayList.add(elcVar);
                }
            } else if (wjcVar4 instanceof flc) {
                if (!TextUtils.isEmpty(((flc) wjcVar4).source)) {
                    arrayList.add(hm0Var.b);
                }
            } else if (wjcVar4 instanceof slc) {
                slc slcVar = (slc) wjcVar4;
                if (slcVar.title == null) {
                    slcVar.title = new urc();
                }
                if (slcVar.rows != null) {
                    for (int i5 = 0; i5 < slcVar.rows.size(); i5++) {
                        lmc lmcVar = slcVar.rows.get(i5);
                        if (lmcVar.cells != null) {
                            for (int i6 = 0; i6 < lmcVar.cells.size(); i6++) {
                                kmc kmcVar = lmcVar.cells.get(i6);
                                if (kmcVar.text == null) {
                                    gqe.c(kmcVar, "");
                                } else {
                                    kmcVar.flags |= 128;
                                }
                                int i7 = kmcVar.colspan;
                                int i8 = kmcVar.flags;
                                if (i7 > 1) {
                                    i = i8 | 2;
                                } else {
                                    i = i8 & (-3);
                                }
                                kmcVar.flags = i;
                                if (kmcVar.rowspan > 1) {
                                    i2 = i | 4;
                                } else {
                                    i2 = i & (-5);
                                }
                                kmcVar.flags = i2;
                            }
                        }
                    }
                }
                if (a5(slcVar)) {
                    arrayList.add(slcVar);
                }
            } else if (wjcVar4 instanceof hkc) {
                hkc hkcVar = (hkc) wjcVar4;
                ArrayList<TL_keyboard.PageButton> arrayList3 = hkcVar.buttons;
                if (arrayList3 != null && !arrayList3.isEmpty()) {
                    arrayList.add(hkcVar);
                }
            } else {
                arrayList.add(wjcVar4);
            }
        }
    }

    public static boolean P2(wjc wjcVar) {
        if (!(wjcVar instanceof llc) && !(wjcVar instanceof dkc) && !(wjcVar instanceof mlc)) {
            return false;
        }
        return true;
    }

    public static void Q2(wjc wjcVar) {
        if (wjcVar != null) {
            if (wjcVar.text == null) {
                wjcVar.text = new urc();
            }
            if (wjcVar instanceof llc) {
                llc llcVar = (llc) wjcVar;
                if (llcVar.language == null) {
                    llcVar.language = "";
                    return;
                }
            }
            if (wjcVar instanceof dkc) {
                dkc dkcVar = (dkc) wjcVar;
                if (dkcVar.caption_text == null) {
                    dkcVar.caption_text = new urc();
                    return;
                }
            }
            if (wjcVar instanceof mlc) {
                mlc mlcVar = (mlc) wjcVar;
                if (mlcVar.caption_text == null) {
                    mlcVar.caption_text = new urc();
                }
            }
        }
    }

    public static void S2(ArrayList arrayList, ArrayList arrayList2, int i, boolean z, int i2, boolean z2, boolean z3) {
        boolean z4 = false;
        if (arrayList2 != null) {
            for (int i3 = 0; i3 < arrayList2.size(); i3++) {
                wjc wjcVar = (wjc) arrayList2.get(i3);
                if (!(wjcVar instanceof dlc) && !(wjcVar instanceof glc)) {
                    if (!z4) {
                        if (wjcVar instanceof ilc) {
                            X1(arrayList, ((ilc) wjcVar).text, i, i2, z2, z3);
                        } else {
                            hm0 hm0Var = new hm0(wjcVar, i, i2);
                            hm0Var.e = z2;
                            hm0Var.f = z3;
                            arrayList.add(hm0Var);
                        }
                        z4 = true;
                    } else {
                        arrayList.add(new hm0(wjcVar, i, z ? 1 : 0));
                    }
                } else {
                    if (!z4) {
                        X1(arrayList, null, i, i2, z2, z3);
                        z4 = true;
                    }
                    T2(arrayList, wjcVar, i + 1);
                }
            }
        }
        if (!z4) {
            X1(arrayList, null, i, i2, z2, z3);
        }
    }

    public static wjc S3(hm0 hm0Var, f47 f47Var) {
        int i;
        boolean G3 = G3(hm0Var.b);
        wjc wjcVar = hm0Var.b;
        if (G3) {
            ArrayList l3 = l3(wjcVar);
            ArrayList arrayList = hm0Var.h;
            if (arrayList != null) {
                i = arrayList.indexOf(f47Var);
            } else {
                i = -1;
            }
            if (i >= 0 && l3 != null && i < l3.size()) {
                return (wjc) l3.get(i);
            }
            return null;
        }
        return wjcVar;
    }

    public static void T2(ArrayList arrayList, wjc wjcVar, int i) {
        int i2 = 0;
        if (wjcVar instanceof glc) {
            ArrayList<emc> arrayList2 = ((glc) wjcVar).items;
            int size = arrayList2.size();
            int i3 = 1;
            while (i2 < size) {
                emc emcVar = arrayList2.get(i2);
                i2++;
                emc emcVar2 = emcVar;
                if (emcVar2 instanceof hmc) {
                    X1(arrayList, ((hmc) emcVar2).text, i, i3, emcVar2.checkbox, emcVar2.checked);
                } else if (emcVar2 instanceof fmc) {
                    int i4 = i3;
                    S2(arrayList, ((fmc) emcVar2).blocks, i, true, i4, emcVar2.checkbox, emcVar2.checked);
                    i3 = i4;
                }
                i3++;
            }
            return;
        }
        ArrayList<zlc> arrayList3 = ((dlc) wjcVar).items;
        int size2 = arrayList3.size();
        while (i2 < size2) {
            zlc zlcVar = arrayList3.get(i2);
            i2++;
            zlc zlcVar2 = zlcVar;
            if (zlcVar2 instanceof cmc) {
                X1(arrayList, ((cmc) zlcVar2).text, i, 0, zlcVar2.checkbox, zlcVar2.checked);
            } else if (zlcVar2 instanceof amc) {
                S2(arrayList, ((amc) zlcVar2).blocks, i, false, 0, zlcVar2.checkbox, zlcVar2.checked);
            }
        }
    }

    public static void T3(defpackage.om9[] r20, java.util.ArrayList r21, defpackage.kgf r22) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.om9.T3(om9[], java.util.ArrayList, kgf):void");
    }

    public static List W3(hm0 hm0Var) {
        if (hm0Var == null) {
            return Collections.EMPTY_LIST;
        }
        if (G3(hm0Var.b)) {
            ArrayList arrayList = hm0Var.h;
            if (arrayList != null) {
                return arrayList;
            }
            return Collections.EMPTY_LIST;
        }
        f47 f47Var = hm0Var.g;
        if (f47Var != null) {
            return Collections.singletonList(f47Var);
        }
        return Collections.EMPTY_LIST;
    }

    public static void X1(ArrayList arrayList, urc urcVar, int i, int i2, boolean z, boolean z2) {
        ?? tLObject = new TLObject();
        if (urcVar == null) {
            urcVar = new urc();
        }
        tLObject.text = urcVar;
        hm0 hm0Var = new hm0(tLObject, i, i2);
        hm0Var.e = z;
        hm0Var.f = z2;
        arrayList.add(hm0Var);
    }

    public static gk9 X3(View view) {
        if (view instanceof cq9) {
            return ((cq9) view).getEditText();
        }
        if (view instanceof qj9) {
            return ((qj9) view).getCaptionEditText();
        }
        if (view instanceof vj9) {
            return ((vj9) view).getEditText();
        }
        return null;
    }

    public static wjc Y3(wjc wjcVar) {
        if (wjcVar instanceof wkc) {
            return new TLObject();
        }
        if (wjcVar instanceof xkc) {
            return new TLObject();
        }
        if (wjcVar instanceof ykc) {
            return new TLObject();
        }
        if (wjcVar instanceof zkc) {
            return new TLObject();
        }
        if (wjcVar instanceof alc) {
            return new TLObject();
        }
        if (wjcVar instanceof blc) {
            return new TLObject();
        }
        if (wjcVar instanceof dkc) {
            return new TLObject();
        }
        if (wjcVar instanceof mlc) {
            return new TLObject();
        }
        if (wjcVar instanceof llc) {
            llc llcVar = new llc();
            llcVar.language = ((llc) wjcVar).language;
            return llcVar;
        } else if (wjcVar instanceof tkc) {
            return new TLObject();
        } else {
            return new TLObject();
        }
    }

    public static tp9 Z2(gk9 gk9Var) {
        for (ViewParent parent = gk9Var.getParent(); parent != null; parent = parent.getParent()) {
            if (parent instanceof tp9) {
                return (tp9) parent;
            }
        }
        return null;
    }

    public static f47 Z3(ds6 ds6Var, String str) {
        boolean z;
        int i;
        f47 f47Var = new f47();
        f47Var.b = ds6Var.b;
        f47Var.e = str;
        f47Var.j = ds6Var.F;
        f47Var.k = ds6Var.G;
        String str2 = ds6Var.h;
        int i2 = 0;
        if (str2 != null && str != null && str.equals(str2)) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            i = 0;
        } else {
            i = ds6Var.J;
        }
        f47Var.l = i;
        if (!z) {
            i2 = ds6Var.K;
        }
        f47Var.m = i2;
        f47Var.a = (byte) 1;
        f47Var.f = 0.0f;
        return f47Var;
    }

    public static boolean a5(slc slcVar) {
        urc urcVar = slcVar.title;
        if (urcVar != null && !TextUtils.isEmpty(eq9.l(urcVar))) {
            return true;
        }
        if (slcVar.rows == null) {
            return false;
        }
        for (int i = 0; i < slcVar.rows.size(); i++) {
            lmc lmcVar = slcVar.rows.get(i);
            for (int i2 = 0; i2 < lmcVar.cells.size(); i2++) {
                if (!gqe.g(lmcVar.cells.get(i2)).isEmpty()) {
                    return true;
                }
            }
        }
        return false;
    }

    public static void b3(ArrayList arrayList, ArrayList arrayList2, Map map) {
        urc urcVar;
        if (arrayList2 != null) {
            int size = arrayList2.size();
            int i = 0;
            while (i < size) {
                Object obj = arrayList2.get(i);
                i++;
                wjc wjcVar = (wjc) obj;
                if (!(wjcVar instanceof dlc) && !(wjcVar instanceof glc)) {
                    if (wjcVar instanceof mkc) {
                        mkc mkcVar = (mkc) wjcVar;
                        if (mkcVar.title == null) {
                            mkcVar.title = new urc();
                        }
                        arrayList.add(new hm0(mkcVar, 0, 0));
                        int size2 = arrayList.size();
                        b3(arrayList, mkcVar.blocks, map);
                        if (arrayList.size() == size2) {
                            arrayList.add(new hm0(new TLObject(), 0, 0));
                        }
                        hm0 hm0Var = new hm0(new TLObject(), 0, 0);
                        hm0Var.i = true;
                        arrayList.add(hm0Var);
                    } else if (wjcVar instanceof ekc) {
                        ekc ekcVar = (ekc) wjcVar;
                        long a = tj9.a();
                        b3(arrayList, ekcVar.blocks, map);
                        for (int size3 = arrayList.size(); size3 < arrayList.size(); size3++) {
                            ((hm0) arrayList.get(size3)).k.add(0, Long.valueOf(a));
                        }
                        if (map != null && (urcVar = ekcVar.caption_text) != null && !(urcVar instanceof isc)) {
                            map.put(Long.valueOf(a), ekcVar.caption_text);
                        }
                    } else {
                        arrayList.add(new hm0(wjcVar, 0, 0));
                    }
                } else {
                    T2(arrayList, wjcVar, 1);
                }
            }
        }
    }

    public static FrameLayout b5(tp9 tp9Var, boolean z) {
        int i;
        wp9 m;
        gqe model = tp9Var.getModel();
        if (model != null) {
            int i2 = Integer.MAX_VALUE;
            if (z) {
                i = -1;
            } else {
                i = Integer.MAX_VALUE;
            }
            kmc kmcVar = null;
            for (kmc kmcVar2 : tp9Var.getSelectedCells()) {
                int a = model.a(kmcVar2);
                int o = z ? (gqe.o(kmcVar2) + model.b(kmcVar2)) - 1 : model.b(kmcVar2);
                if (!z ? o < i || (o == i && a < i2) : o > i || (o == i && a < i2)) {
                    kmcVar = kmcVar2;
                    i2 = a;
                    i = o;
                }
            }
            if (kmcVar != null && (m = tp9Var.getGrid().m(kmcVar)) != null) {
                return m;
            }
        }
        return tp9Var;
    }

    public static ArrayList c3(trc trcVar, HashMap hashMap) {
        ArrayList arrayList = new ArrayList();
        b3(arrayList, trcVar.blocks, hashMap);
        return arrayList;
    }

    public static ArrayList l3(wjc wjcVar) {
        if (wjcVar instanceof jkc) {
            return ((jkc) wjcVar).items;
        }
        if (wjcVar instanceof olc) {
            return ((olc) wjcVar).items;
        }
        return null;
    }

    public static int[] n5(tp9 tp9Var) {
        int i;
        int i2;
        gqe gqeVar = tp9Var.J;
        if (gqeVar != null) {
            i = gqeVar.g.size();
        } else {
            i = 0;
        }
        while (i >= 0) {
            gk9 n = tp9Var.n(i);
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

    public static boolean q3(wjc wjcVar) {
        if (!(wjcVar instanceof elc) && !(wjcVar instanceof zjc) && !(wjcVar instanceof okc) && !I3(wjcVar)) {
            return false;
        }
        return true;
    }

    public static boolean q4(gk9 gk9Var, float f, float f2) {
        int[] iArr;
        if (gk9Var != null && gk9Var.getVisibility() == 0) {
            gk9Var.getLocationOnScreen(new int[2]);
            float f3 = f - iArr[0];
            float f4 = f2 - iArr[1];
            if (f3 >= 0.0f && f4 >= 0.0f && f3 <= gk9Var.getWidth() && f4 <= gk9Var.getHeight()) {
                int offsetForPosition = gk9Var.getOffsetForPosition(f3, f4);
                if (offsetForPosition < 0) {
                    offsetForPosition = 0;
                }
                gk9Var.Q();
                gk9Var.setSelection(Math.max(0, Math.min(offsetForPosition, gk9Var.length())));
                return true;
            }
        }
        return false;
    }

    public void setEditTextsLocked(boolean z) {
        for (int i = 0; i < getChildCount(); i++) {
            View childAt = getChildAt(i);
            if (childAt instanceof cq9) {
                ((cq9) childAt).setLocked(z);
            } else if (childAt instanceof tp9) {
                ((tp9) childAt).setLocked(z);
            } else if (childAt instanceof qj9) {
                ((qj9) childAt).getCaptionEditText().setLocked(z);
            } else if (childAt instanceof vj9) {
                ((vj9) childAt).setLocked(z);
            } else if (childAt instanceof zj9) {
                childAt.invalidate();
            }
        }
    }

    public static int u4(int i, hm0 hm0Var, boolean z) {
        int i2;
        if (hm0Var == null) {
            return pm.M(2.0f);
        }
        if (z) {
            i2 = hm0Var.l;
        } else {
            i2 = hm0Var.m;
        }
        int size = hm0Var.k.size() - i2;
        return dd8.x(16.0f, Math.max(0, i - size), pm.M(2.0f));
    }

    public static int v4(hm0 hm0Var, hm0 hm0Var2) {
        ArrayList arrayList = hm0Var.k;
        int i = 0;
        if (hm0Var2 == null) {
            return 0;
        }
        ArrayList arrayList2 = hm0Var2.k;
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
        this.U3 = new dl9(this.z4);
        K4();
        this.U3.j();
        mm9 mm9Var = this.s3;
        if (mm9Var != null) {
            mm9Var.d0();
        }
    }

    public final void A4(hm0 hm0Var, f47 f47Var) {
        int i;
        if (hm0Var == null) {
            return;
        }
        if (G3(hm0Var.b)) {
            ArrayList l3 = l3(hm0Var.b);
            ArrayList arrayList = hm0Var.h;
            if (arrayList != null) {
                i = arrayList.indexOf(f47Var);
            } else {
                i = -1;
            }
            if (i >= 0) {
                hm0Var.h.remove(i);
                if (l3 != null && i < l3.size()) {
                    l3.remove(i);
                }
            }
            if (hm0Var.h.isEmpty()) {
                B4(hm0Var);
                return;
            }
            int size = hm0Var.h.size();
            kgf kgfVar = this.j3;
            if (size == 1) {
                ylc ylcVar = hm0Var.b.caption;
                wjc wjcVar = (wjc) l3.get(0);
                hm0Var.b = wjcVar;
                wjcVar.caption = ylcVar;
                hm0Var.g = (f47) hm0Var.h.get(0);
                hm0Var.h = null;
                kgfVar.O(true);
                x4(hm0Var);
                return;
            }
            kgfVar.O(true);
            x4(hm0Var);
            return;
        }
        B4(hm0Var);
    }

    public final boolean B3() {
        int i;
        cm9 cm9Var = this.y3;
        if (cm9Var != null && cm9Var.w() && (i = cm9Var.p0) == cm9Var.s0 && i >= 0 && i < this.A4.size()) {
            return L4(i) instanceof qj9;
        }
        return false;
    }

    public final void B4(hm0 hm0Var) {
        ArrayList arrayList = this.w3;
        int indexOf = arrayList.indexOf(hm0Var);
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
            hm0 hm0Var = (hm0) arrayList.get(i);
            boolean z = hm0Var.i;
            ArrayList arrayList2 = hm0Var.k;
            if (!z) {
                for (int i2 = 0; i2 < arrayList2.size(); i2++) {
                    Map.EL.merge(hashMap, (Long) arrayList2.get(i2), 1, new f11((byte) 1));
                }
            }
            i++;
        }
        boolean z2 = false;
        for (int i3 = 0; i3 < arrayList.size(); i3++) {
            hm0 hm0Var2 = (hm0) arrayList.get(i3);
            ArrayList arrayList3 = hm0Var2.k;
            if (arrayList3.size() == 1 && (hm0Var2.b instanceof ilc)) {
                Long l = (Long) arrayList3.get(0);
                l.getClass();
                Integer num = (Integer) hashMap.get(l);
                if (num != null && num.intValue() == 1) {
                    ?? tLObject = new TLObject();
                    urc urcVar = hm0Var2.b.text;
                    if (urcVar == null) {
                        urcVar = new urc();
                    }
                    tLObject.text = urcVar;
                    urc urcVar2 = (urc) this.x3.remove(l);
                    if (urcVar2 == null) {
                        urcVar2 = new urc();
                    }
                    tLObject.caption_text = urcVar2;
                    hm0Var2.b = tLObject;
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
                hm0 hm0Var = (hm0) arrayList.get(i);
                if (hm0Var.c > 0 && hm0Var.d > 0 && !J3(hm0Var.b)) {
                    int i2 = hm0Var.c;
                    int i3 = 1;
                    for (int i4 = i - 1; i4 >= 0; i4--) {
                        hm0 hm0Var2 = (hm0) arrayList.get(i4);
                        int i5 = hm0Var2.c;
                        if (i5 < i2) {
                            break;
                        }
                        if (i5 == i2 && !J3(hm0Var2.b)) {
                            if (hm0Var2.d <= 0) {
                                break;
                            }
                            i3++;
                        }
                    }
                    hm0Var.d = i3;
                }
                i++;
            } else {
                return;
            }
        }
    }

    public final ArrayList D2() {
        TLRPC.Document document;
        f47 f47Var;
        TLRPC.Document document2;
        ArrayList arrayList = new ArrayList();
        HashSet hashSet = new HashSet();
        int i = 0;
        while (true) {
            ArrayList arrayList2 = this.w3;
            if (i < arrayList2.size()) {
                hm0 hm0Var = (hm0) arrayList2.get(i);
                if ((hm0Var.b instanceof okc) && (f47Var = hm0Var.g) != null && f47Var.b() && (document2 = hm0Var.g.h) != null) {
                    ((okc) hm0Var.b).document_id = document2.id;
                }
                for (f47 f47Var2 : W3(hm0Var)) {
                    if (f47Var2.b() && (document = f47Var2.h) != null) {
                        long j = document.id;
                        if (j != 0 && document.access_hash != 0 && hashSet.add(Long.valueOf(j))) {
                            arrayList.add(f47Var2.h);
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
        cm9 cm9Var = this.y3;
        if (cm9Var != null && cm9Var.w() && (i = cm9Var.p0) == cm9Var.s0 && C3(J4(i))) {
            return true;
        }
        return false;
    }

    public final void D4(String str) {
        cm9 cm9Var = this.y3;
        b2(cm9Var.p0, cm9Var.r0, cm9Var.s0, cm9Var.u0, str.split("\n", -1));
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
            for (f47 f47Var : W3((hm0) arrayList2.get(i))) {
                if (f47Var.b() && (document = f47Var.h) != null && hashSet.add(Long.valueOf(document.id))) {
                    arrayList.add(f47Var.h);
                }
            }
            i++;
        }
        return arrayList;
    }

    public final f47 E4(wjc wjcVar) {
        TLRPC.Photo photo;
        ArrayList<TLRPC.Photo> arrayList;
        if (wjcVar instanceof zjc) {
            TLRPC.Document X2 = X2(((zjc) wjcVar).audio_id);
            if (X2 != null) {
                f47 f47Var = new f47();
                f47Var.c = true;
                f47Var.a = (byte) 2;
                f47Var.h = X2;
                f47Var.i = X2;
                return f47Var;
            }
        } else if (wjcVar instanceof okc) {
            TLRPC.Document X22 = X2(((okc) wjcVar).document_id);
            if (X22 != null) {
                f47 f47Var2 = new f47();
                f47Var2.d = true;
                f47Var2.a = (byte) 2;
                f47Var2.h = X22;
                return f47Var2;
            }
        } else {
            if (wjcVar instanceof wlc) {
                wlc wlcVar = (wlc) wjcVar;
                TLRPC.Document X23 = X2(wlcVar.video_id);
                if (X23 != null) {
                    f47 f47Var3 = new f47();
                    f47Var3.b = true;
                    f47Var3.a = (byte) 2;
                    f47Var3.h = X23;
                    f47Var3.n = wlcVar.spoiler;
                    for (int i = 0; i < X23.attributes.size(); i++) {
                        if (X23.attributes.get(i) instanceof qvb) {
                            qvb qvbVar = (qvb) X23.attributes.get(i);
                            f47Var3.j = qvbVar.w;
                            f47Var3.k = qvbVar.h;
                            return f47Var3;
                        }
                    }
                    return f47Var3;
                }
            } else if (wjcVar instanceof jlc) {
                jlc jlcVar = (jlc) wjcVar;
                long j = jlcVar.photo_id;
                int i2 = (j > 0L ? 1 : (j == 0L ? 0 : -1));
                if (i2 == 0) {
                    photo = null;
                } else {
                    int i3 = 0;
                    loop1: while (true) {
                        if (i3 < this.w3.size()) {
                            for (f47 f47Var4 : W3((hm0) this.w3.get(i3))) {
                                if (f47Var4 != null && (photo = f47Var4.g) != null && photo.id == j) {
                                    break loop1;
                                }
                            }
                            i3++;
                        } else {
                            trc trcVar = this.v3;
                            if (trcVar != null && (arrayList = trcVar.photos) != null) {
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
                            HashMap hashMap = mn9.a;
                            synchronized (mn9.class) {
                                if (i2 == 0) {
                                    photo = null;
                                } else {
                                    photo = (TLRPC.Photo) mn9.a.get(Long.valueOf(j));
                                }
                            }
                        }
                    }
                }
                if (photo != null) {
                    f47 f47Var5 = new f47();
                    f47Var5.a = (byte) 2;
                    f47Var5.g = photo;
                    f47Var5.n = jlcVar.spoiler;
                    TLRPC.PhotoSize y = le4.y(photo.sizes, pm.b1(false), false, null, false);
                    if (y != null) {
                        f47Var5.j = y.w;
                        f47Var5.k = y.h;
                    }
                    return f47Var5;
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
            for (f47 f47Var : W3((hm0) arrayList2.get(i))) {
                if (f47Var.b() && (photo = f47Var.g) != null && hashSet.add(Long.valueOf(photo.id))) {
                    arrayList.add(f47Var.g);
                }
            }
            i++;
        }
        return arrayList;
    }

    public final void F4(hm0 hm0Var) {
        wjc wjcVar;
        if (this.v3 != null && hm0Var != null && (wjcVar = hm0Var.b) != null) {
            boolean G3 = G3(wjcVar);
            wjc wjcVar2 = hm0Var.b;
            if (G3) {
                ArrayList l3 = l3(wjcVar2);
                hm0Var.h = new ArrayList();
                if (l3 != null) {
                    for (int i = 0; i < l3.size(); i++) {
                        f47 E4 = E4((wjc) l3.get(i));
                        ArrayList arrayList = hm0Var.h;
                        if (E4 == null) {
                            E4 = new f47();
                        }
                        arrayList.add(E4);
                    }
                    return;
                }
                return;
            }
            f47 E42 = E4(wjcVar2);
            if (E42 != null) {
                hm0Var.g = E42;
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
                for (f47 f47Var : W3((hm0) arrayList2.get(i))) {
                    if (f47Var.b() && (photo = f47Var.g) != null && hashSet.add(Long.valueOf(photo.id))) {
                        arrayList.add(f47Var.g);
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
            hm0 hm0Var = (hm0) obj;
            boolean G3 = G3(hm0Var.b);
            wjc wjcVar = hm0Var.b;
            if (G3) {
                ArrayList l3 = l3(wjcVar);
                ArrayList arrayList3 = new ArrayList();
                ArrayList arrayList4 = new ArrayList();
                if (l3 != null) {
                    int size2 = l3.size();
                    int i2 = 0;
                    while (i2 < size2) {
                        Object obj2 = l3.get(i2);
                        i2++;
                        wjc wjcVar2 = (wjc) obj2;
                        f47 E4 = E4(wjcVar2);
                        if (E4 != null) {
                            arrayList3.add(wjcVar2);
                            arrayList4.add(E4);
                        }
                    }
                    l3.clear();
                    l3.addAll(arrayList3);
                }
                if (!arrayList4.isEmpty()) {
                    hm0Var.h = arrayList4;
                    arrayList2.add(hm0Var);
                }
            } else if (!(wjcVar instanceof jlc) && !(wjcVar instanceof wlc) && !(wjcVar instanceof zjc) && !(wjcVar instanceof okc)) {
                arrayList2.add(hm0Var);
            } else {
                f47 E42 = E4(wjcVar);
                if (E42 != null) {
                    hm0Var.g = E42;
                    arrayList2.add(hm0Var);
                }
            }
        }
        return arrayList2;
    }

    public final void H2() {
        dl9 dl9Var = this.U3;
        if (dl9Var != null) {
            dl9Var.h();
        }
        ArrayList arrayList = this.w3;
        SpannableStringBuilder g = tn9.g(arrayList);
        L2();
        arrayList.clear();
        HashMap hashMap = this.x3;
        hashMap.clear();
        this.v3 = null;
        b3(arrayList, tn9.b(g), hashMap);
        this.j3.O(false);
        dl9 dl9Var2 = this.U3;
        if (dl9Var2 != null) {
            dl9Var2.h();
        }
        mm9 mm9Var = this.s3;
        if (mm9Var != null) {
            mm9Var.onContentChanged();
            mm9Var.d0();
        }
    }

    public final void H4(int i, int i2, int i3) {
        gk9 editText;
        if (i >= 0) {
            View m = this.i3.m(i);
            if (m instanceof cq9) {
                cq9 cq9Var = (cq9) m;
                if (i2 == 1 && cq9Var.l()) {
                    editText = cq9Var.getAuthorEditText();
                } else {
                    editText = cq9Var.getEditText();
                }
                editText.Q();
                editText.setSelection(Math.max(0, Math.min(i3, editText.length())));
            } else if (m instanceof tp9) {
                tp9 tp9Var = (tp9) m;
                gk9 n = tp9Var.n(i2);
                if (n == null) {
                    n = tp9Var.n(0);
                }
                if (n != null) {
                    n.Q();
                    n.setSelection(Math.max(0, Math.min(i3, n.length())));
                }
            } else if (m instanceof qj9) {
                gk9 captionEditText = ((qj9) m).getCaptionEditText();
                captionEditText.Q();
                captionEditText.setSelection(Math.max(0, Math.min(i3, captionEditText.length())));
            }
        }
    }

    public final hm0 I2() {
        int i;
        hm0 J4;
        hm0 V2 = V2();
        if (V2 != null) {
            return V2;
        }
        cm9 cm9Var = this.y3;
        if (cm9Var != null && (i = cm9Var.p0) >= 0 && (J4 = J4(i)) != null) {
            return J4;
        }
        return null;
    }

    public final void I4() {
        for (int i = 0; i < getChildCount(); i++) {
            View childAt = getChildAt(i);
            if (childAt instanceof gj9) {
                gj9 gj9Var = (gj9) childAt;
                gj9Var.b.a(gj9Var.a, new s09(gj9Var, (byte) 10));
            }
        }
        invalidate();
    }

    public final void J2() {
        ArrayList arrayList;
        cm9 cm9Var = this.y3;
        int i = cm9Var.p0;
        int i2 = cm9Var.r0;
        int i3 = cm9Var.s0;
        if (!b2(i, i2, i3, cm9Var.u0, new String[]{""})) {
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
                hm0 hm0Var = (hm0) arrayList3.get(max);
                if (hm0Var.t == 0 && arrayList.indexOf(hm0Var) >= 0) {
                    arrayList2.add(hm0Var);
                }
                max++;
            }
            if (!arrayList2.isEmpty()) {
                dl9 dl9Var = this.U3;
                if (dl9Var != null) {
                    dl9Var.d();
                }
                int indexOf = arrayList.indexOf(arrayList2.get(0));
                arrayList.removeAll(arrayList2);
                if (arrayList.isEmpty()) {
                    arrayList.add(new hm0(new TLObject(), 0, 0));
                }
                HashMap hashMap = this.x3;
                if (!hashMap.isEmpty()) {
                    HashSet hashSet = new HashSet();
                    for (int i4 = 0; i4 < arrayList.size(); i4++) {
                        hashSet.addAll(((hm0) arrayList.get(i4)).k);
                    }
                    hashMap.keySet().retainAll(hashSet);
                }
                C2();
                b4();
                C4();
                cm9Var.e(false);
                this.j3.O(false);
                dl9 dl9Var2 = this.U3;
                if (dl9Var2 != null) {
                    dl9Var2.h();
                }
                post(new kl9(this, (hm0) arrayList.get(Math.max(0, Math.min(indexOf, arrayList.size() - 1))), (byte) 0));
            }
        }
    }

    public final hm0 J4(int i) {
        if (i >= 0) {
            ArrayList arrayList = this.A4;
            if (i < arrayList.size()) {
                return (hm0) arrayList.get(i);
            }
            return null;
        }
        return null;
    }

    public final boolean K2() {
        cm9 cm9Var = this.y3;
        if (cm9Var != null && cm9Var.w()) {
            cm9Var.e(false);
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
        arrayList.add(new hm0(new TLObject(), 0, 0));
        arrayList.add(new hm0(new TLObject(), 0, 0));
        this.j3.O(false);
    }

    public final void L2() {
        cm9 cm9Var = this.y3;
        if (cm9Var != null) {
            cm9Var.e(true);
        }
        R2();
        s3();
        IdentityHashMap identityHashMap = this.k4;
        for (rn9 rn9Var : identityHashMap.values()) {
            rn9Var.b();
        }
        identityHashMap.clear();
        IdentityHashMap identityHashMap2 = this.l4;
        for (nn9 nn9Var : identityHashMap2.values()) {
            nn9Var.a();
        }
        identityHashMap2.clear();
    }

    public final boolean L3() {
        int i;
        hm0 J4;
        cm9 cm9Var = this.y3;
        if (cm9Var != null && cm9Var.w() && (i = cm9Var.p0) == cm9Var.s0 && i >= 0 && i < this.A4.size() && cm9Var.q0 == 1 && cm9Var.t0 == 1 && (J4 = J4(i)) != null && cq9.n(J4.b)) {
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
            if (C3((hm0) arrayList.get(i3))) {
                i2++;
            } else if (((hm0) arrayList.get(i3)).i) {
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
                    hm0 hm0Var = (hm0) arrayList.get(i);
                    if (!hm0Var.i && !C3(hm0Var)) {
                        if (!hm0Var.k.isEmpty() || cq9.n(hm0Var.b)) {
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
        cm9 cm9Var = this.y3;
        if (cm9Var != null && cm9Var.w()) {
            int indexOf = arrayList.indexOf(J4(cm9Var.p0));
            int indexOf2 = arrayList.indexOf(J4(cm9Var.s0));
            if (indexOf >= 0 && indexOf2 >= 0) {
                return new int[]{Math.min(indexOf, indexOf2), Math.max(indexOf, indexOf2)};
            }
            return null;
        }
        hm0 V2 = V2();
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

    public final gk9 N2(int i) {
        if (!C3(J4(i))) {
            return null;
        }
        View L4 = L4(i);
        if (!(L4 instanceof vj9)) {
            return null;
        }
        return ((vj9) L4).getEditText();
    }

    public final boolean N3() {
        cm9 cm9Var = this.y3;
        if (cm9Var != null && cm9Var.w()) {
            int i = cm9Var.p0;
            int i2 = cm9Var.s0;
            if (i >= 0 && i2 >= 0 && i2 >= i) {
                boolean z = false;
                while (i <= i2) {
                    hm0 J4 = J4(i);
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
        cm9 cm9Var = this.y3;
        if (cm9Var != null && cm9Var.w()) {
            if (Q3()) {
                int i5 = cm9Var.p0;
                int i6 = cm9Var.q0;
                int i7 = cm9Var.t0;
                int i8 = cm9Var.r0;
                int i9 = cm9Var.u0;
                for (int i10 = i6; i10 <= i7; i10++) {
                    gk9 Z4 = Z4(i5, i10);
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
                gk9 N2 = N2(cm9Var.p0);
                if (N2 != null && Math.max(0, Math.min(Math.min(cm9Var.r0, cm9Var.u0), N2.length())) < Math.max(0, Math.min(Math.max(cm9Var.r0, cm9Var.u0), N2.length()))) {
                    return true;
                }
            } else if (B3()) {
                gk9 x2 = x2(cm9Var.p0);
                if (x2 != null) {
                    int i11 = cm9Var.r0;
                    int i12 = cm9Var.u0;
                    if (Math.max(0, Math.min(Math.min(i11, i12), x2.length())) < Math.max(0, Math.min(Math.max(i11, i12), x2.length()))) {
                        return true;
                    }
                }
            } else {
                boolean L3 = L3();
                int i13 = cm9Var.p0;
                if (L3) {
                    gk9 t4 = t4(i13);
                    if (t4 != null) {
                        int i14 = cm9Var.r0;
                        int i15 = cm9Var.u0;
                        if (Math.max(0, Math.min(Math.min(i14, i15), t4.length())) < Math.max(0, Math.min(Math.max(i14, i15), t4.length()))) {
                            return true;
                        }
                    }
                } else {
                    int i16 = cm9Var.s0;
                    int i17 = cm9Var.r0;
                    int i18 = cm9Var.u0;
                    if (i13 >= 0 && i16 >= 0 && i16 >= i13 && i16 < this.A4.size()) {
                        for (int i19 = i13; i19 <= i16; i19++) {
                            hm0 J4 = J4(i19);
                            if (J4 != null) {
                                if (J4.t == 0) {
                                    wjc wjcVar = J4.b;
                                    if (!F3(wjcVar)) {
                                        continue;
                                    } else if (wjcVar instanceof llc) {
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
        mm9 mm9Var = this.s3;
        if (mm9Var != null) {
            mm9Var.H();
        }
    }

    public final boolean O3(int r8, int r9, int r10, int r11, int r12) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.om9.O3(int, int, int, int, int):boolean");
    }

    public final int[] O4() {
        cm9 cm9Var = this.y3;
        if (cm9Var != null) {
            int i = cm9Var.p0;
            int i2 = cm9Var.s0;
            if (i >= 0 && i2 >= 0) {
                hm0 J4 = J4(i);
                hm0 J42 = J4(i2);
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
        mm9 mm9Var = this.s3;
        if (mm9Var != null) {
            mm9Var.Y();
        }
        I4();
    }

    public final boolean P3(int i, int i2, int i3, int i4, int i5, int i6) {
        int i7;
        int i8;
        boolean z = false;
        for (int i9 = i3; i9 <= i5; i9++) {
            gk9 Z4 = Z4(i2, i9);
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

    public final void P4(gk9 gk9Var) {
        gk9Var.g2 = this.u3;
        gk9Var.E(new v72(this, (byte) 4));
    }

    @Override
    public final void Q1(rc9 rc9Var) {
        mm9 mm9Var = this.s3;
        if (mm9Var != null && rc9Var != null) {
            View view = rc9Var.a;
            int[] iArr = new int[2];
            view.getLocationOnScreen(iArr);
            view.getWidth();
            this.e4 = mm9Var.i(view.getHeight() + iArr[1]);
        }
    }

    public final boolean Q3() {
        cm9 cm9Var = this.y3;
        if (cm9Var != null && cm9Var.w()) {
            int i = cm9Var.p0;
            int i2 = cm9Var.s0;
            hm0 J4 = J4(i);
            if (i == i2 && J4 != null && (J4.b instanceof slc)) {
                return true;
            }
            return false;
        }
        return false;
    }

    public final void Q4(defpackage.tp9 r36) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.om9.Q4(tp9):void");
    }

    @Override
    public final void R1(rc9 rc9Var) {
        hm0 hm0Var = this.d4;
        this.d4 = null;
        this.e4 = false;
        if (hm0Var != null) {
            dl9 dl9Var = this.U3;
            if (dl9Var != null) {
                dl9Var.d();
            }
            B4(hm0Var);
            dl9 dl9Var2 = this.U3;
            if (dl9Var2 != null) {
                dl9Var2.h();
            }
            mm9 mm9Var = this.s3;
            if (mm9Var != null) {
                mm9Var.onContentChanged();
            }
        } else if (rc9Var != null) {
            View view = rc9Var.a;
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
        wx5 wx5Var = this.u4;
        if (wx5Var != null) {
            this.u4 = null;
            wx5Var.v();
        }
        tp9 tp9Var = this.t4;
        if (tp9Var != null) {
            LinkedHashSet linkedHashSet = tp9Var.L;
            if (!linkedHashSet.isEmpty()) {
                linkedHashSet.clear();
                tp9Var.w.invalidate();
                tp9Var.v();
            }
            this.t4 = null;
        }
        this.w4 = -1;
        this.v4 = -1;
        setEditTextsLocked(false);
    }

    public final boolean R3() {
        us usVar = gg7.w1(this.q3).r4;
        int i = 0;
        int i2 = 0;
        while (true) {
            ArrayList arrayList = this.w3;
            if (i >= arrayList.size()) {
                break;
            }
            i2 += W3((hm0) arrayList.get(i)).size();
            i++;
        }
        ArrayList e3 = e3();
        ?? obj = new Object();
        obj.d = i2;
        obj.b = e3.size() + obj.b;
        for (int i3 = 0; i3 < e3.size(); i3++) {
            el9.b((wjc) e3.get(i3), 1, obj);
        }
        if (obj.a > usVar.n0.f() || obj.b > usVar.o0.f() || obj.c > usVar.p0.f() || obj.d > usVar.q0.f() || obj.e > usVar.r0.f()) {
            return false;
        }
        return true;
    }

    public final cq9 R4() {
        cm9 cm9Var = this.y3;
        if (cm9Var != null && cm9Var.w()) {
            int i = cm9Var.p0;
            int i2 = cm9Var.s0;
            hm0 J4 = J4(i);
            if (i == i2 && J4 != null && F3(J4.b)) {
                return z2(i);
            }
            return null;
        }
        return null;
    }

    @Override
    public final void S1(rc9 rc9Var) {
        int b;
        aff G;
        hm0 hm0Var = null;
        if (rc9Var != null && (b = rc9Var.b()) >= 0 && (G = this.j3.G(b)) != null) {
            Object obj = G.H;
            if (obj instanceof hm0) {
                hm0Var = (hm0) obj;
            }
        }
        this.d4 = hm0Var;
        this.e4 = false;
        mm9 mm9Var = this.s3;
        if (mm9Var != null) {
            mm9Var.B();
        }
    }

    public final Editable S4(int i, int i2, int i3, int i4) {
        if (i == i3) {
            if (C3(J4(i))) {
                gk9 N2 = N2(i);
                if (N2 != null) {
                    return N2.getText();
                }
                return null;
            } else if (L3()) {
                gk9 t4 = t4(i);
                if (t4 != null) {
                    return t4.getText();
                }
                return null;
            } else {
                hm0 J4 = J4(i);
                if (J4 != null && F3(J4.b)) {
                    int m2 = m2(i);
                    if (dd8.y(i2, i4, m2, 0) < dd8.w(i2, i4, m2, 0)) {
                        cq9 z2 = z2(i);
                        if (z2 != null) {
                            return z2.getEditText().getText();
                        }
                        return cq9.z(J4.b);
                    }
                    return null;
                }
                return null;
            }
        }
        return null;
    }

    public final defpackage.wjc T4(defpackage.hm0 r3, int r4, int r5) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.om9.T4(hm0, int, int):wjc");
    }

    public final gk9 U2() {
        View findFocus = findFocus();
        if (findFocus instanceof gk9) {
            return (gk9) findFocus;
        }
        for (int i = 0; i < getChildCount(); i++) {
            View childAt = getChildAt(i);
            if (childAt instanceof cq9) {
                return ((cq9) childAt).getEditText();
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
                int length = cq9.y(((hm0) arrayList.get(i2)).b).length();
                if (i <= i3 + length) {
                    return new int[]{i2, i - i3};
                }
                i3 += length + 1;
                i2++;
            } else {
                int size2 = arrayList.size() - 1;
                return new int[]{size2, cq9.y(((hm0) this.Y3.get(size2)).b).length()};
            }
        }
    }

    public final boolean U4(int r10, int r11, int r12, int r13, java.util.ArrayList r14) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.om9.U4(int, int, int, int, java.util.ArrayList):boolean");
    }

    public final boolean V1(hm0 hm0Var, hm0 hm0Var2, int i) {
        float f;
        if (F3(hm0Var.b)) {
            wjc wjcVar = hm0Var2.b;
            ArrayList arrayList = hm0Var2.k;
            if (F3(wjcVar)) {
                View L1 = L1(hm0Var2);
                if (L1 instanceof cq9) {
                    gk9 editText = ((cq9) L1).getEditText();
                    if (editText.isFocused()) {
                        SpannableStringBuilder z = cq9.z(hm0Var.b);
                        Paint.FontMetricsInt fontMetricsInt = editText.getPaint().getFontMetricsInt();
                        if (H3(hm0Var.b)) {
                            f = 0.85f;
                        } else {
                            f = 1.0f;
                        }
                        CharSequence n = wx3.n(z, fontMetricsInt, false, null, 0, f, 0);
                        int length = n.length();
                        Editable text = editText.getText();
                        if (text != null && n.length() != 0) {
                            editText.m2 = true;
                            text.insert(0, n);
                            editText.m2 = false;
                        }
                        cq9.b(hm0Var.b, editText.getText());
                        hm0Var2.b = hm0Var.b;
                        hm0Var2.c = hm0Var.c;
                        hm0Var2.d = hm0Var.d;
                        hm0Var2.e = hm0Var.e;
                        hm0Var2.f = hm0Var.f;
                        arrayList.clear();
                        arrayList.addAll(hm0Var.k);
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

    public final hm0 V2() {
        for (int i = 0; i < getChildCount(); i++) {
            View childAt = getChildAt(i);
            if (childAt instanceof cq9) {
                cq9 cq9Var = (cq9) childAt;
                if (cq9Var.getEditText().isFocused() || (cq9Var.l() && cq9Var.h.isFocused())) {
                    return cq9Var.getRow();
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
                hm0 hm0Var = (hm0) arrayList.get(i3);
                if (C3(hm0Var)) {
                    i2++;
                } else if (hm0Var.i && i2 - 1 == 0) {
                    return i3;
                }
                i3++;
            } else {
                return arrayList.size();
            }
        }
    }

    public final void V4(View view) {
        rc9 W;
        int b;
        if (view != null && this.k3 != null && this.n3 && (W = W(view)) != null && (b = W.b()) >= 0 && this.j3.H(b) >= 0) {
            this.L3 = true;
            cm9 cm9Var = this.y3;
            if (cm9Var.w()) {
                cm9Var.e(false);
            }
            try {
                view.performHapticFeedback(0);
            } catch (Exception unused) {
            }
            this.k3.s(W);
        }
    }

    public final void W1(defpackage.wjc r9) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.om9.W1(wjc):void");
    }

    public final tp9 W2() {
        View findFocus = findFocus();
        if (findFocus instanceof gk9) {
            return Z2((gk9) findFocus);
        }
        return null;
    }

    public final void W4(hm0 hm0Var, f47 f47Var, ds6 ds6Var) {
        float f;
        rn9 rn9Var = (rn9) this.k4.remove(f47Var);
        if (rn9Var != null) {
            rn9Var.b();
        }
        IdentityHashMap identityHashMap = this.l4;
        nn9 nn9Var = (nn9) identityHashMap.remove(f47Var);
        if (nn9Var != null) {
            nn9Var.a();
        }
        f47Var.a = (byte) 1;
        f47Var.f = 0.0f;
        nn9 nn9Var2 = new nn9(this.q3, ds6Var, new c27(this, f47Var, hm0Var, (byte) 13));
        identityHashMap.put(f47Var, nn9Var2);
        if (!nn9Var2.f && !nn9Var2.h && !nn9Var2.n) {
            nn9Var2.f = true;
            int i = ds6Var.F;
            int i2 = ds6Var.G;
            if (i <= 0 || i2 <= 0) {
                try {
                    BitmapFactory.Options options = new BitmapFactory.Options();
                    options.inJustDecodeBounds = true;
                    BitmapFactory.decodeFile(ds6Var.I, options);
                    i = options.outWidth;
                    i2 = options.outHeight;
                } catch (Exception unused) {
                }
            }
            bmf bmfVar = null;
            r8 = null;
            ArrayList arrayList = null;
            bmfVar = null;
            if (i > 0 && i2 > 0) {
                int i3 = ds6Var.J;
                if (i3 == 90 || i3 == 270) {
                    int i4 = i2;
                    i2 = i;
                    i = i4;
                }
                bmf bmfVar2 = new bmf();
                bmfVar2.a = 0L;
                bmfVar2.d = 0.0f;
                long j = 3000;
                bmfVar2.b = Math.min(3000L, ds6Var.t);
                while (true) {
                    long j2 = bmfVar2.b;
                    if (j2 > 0) {
                        if (j2 < 1000) {
                            bmfVar2.b = j2 << 1;
                        } else {
                            j = j2;
                            break;
                        }
                    } else {
                        bmfVar2.b = 3000L;
                        break;
                    }
                }
                bmfVar2.e = (float) j;
                bmfVar2.f = 1;
                bmfVar2.g = 0;
                bmfVar2.o = ds6Var.I;
                bmfVar2.q = (int) ((f / 1000.0f) * 115200.0f);
                bmfVar2.r = j;
                bmfVar2.n = 30;
                bmfVar2.w = j;
                bmfVar2.B = ds6Var.o;
                String str = ds6Var.k;
                if (str != null) {
                    bmfVar2.C = str;
                    ArrayList arrayList2 = ds6Var.q;
                    if (arrayList2 != null && !arrayList2.isEmpty()) {
                        arrayList = ds6Var.q;
                    }
                    bmfVar2.H = arrayList;
                } else {
                    bmfVar2.C = ds6Var.j;
                    bmfVar2.H = ds6Var.p;
                }
                bmfVar2.J = true;
                wr6 wr6Var = ds6Var.A;
                if (wr6Var != null) {
                    int i5 = wr6Var.k;
                    if (i5 == 90 || i5 == 270) {
                        int i6 = i2;
                        i2 = i;
                        i = i6;
                    }
                    i = (int) (i * wr6Var.e);
                    i2 = (int) (i2 * wr6Var.f);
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
                    i7 = loa.h(i7, 16.0f, 1) << 4;
                }
                if (i8 % 16 != 0) {
                    i8 = loa.h(i8, 16.0f, 1) << 4;
                }
                bmfVar2.k = i7;
                bmfVar2.h = i7;
                bmfVar2.l = i8;
                bmfVar2.i = i8;
                bmfVar2.m = -1;
                bmfVar2.u = true;
                bmfVar2.c = 0L;
                bmfVar = bmfVar2;
            }
            nn9Var2.d = bmfVar;
            if (bmfVar != null && bmfVar.b()) {
                fac facVar = new fac();
                facVar.id = 1;
                String absolutePath = new File(le4.B(4), "rich_anim_" + oia.p() + ".mp4").getAbsolutePath();
                nn9Var2.e = absolutePath;
                facVar.attachPath = absolutePath;
                z77 z77Var = new z77(nn9Var2.a, facVar, null, false, false);
                nn9Var2.c = z77Var;
                z77Var.r0 = nn9Var2.d;
                ws7 f4 = ws7.f(nn9Var2.a);
                f4.a(nn9Var2, ws7.c2);
                f4.a(nn9Var2, ws7.d2);
                f4.a(nn9Var2, ws7.e2);
                MediaController.x().e0(nn9Var2.c, false, false, false);
                return;
            }
            nn9Var2.b();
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
            for (f47 f47Var : W3((hm0) this.w3.get(i3))) {
                if (f47Var != null && (document = f47Var.h) != null && document.id == j) {
                    return document;
                }
            }
        }
        trc trcVar = this.v3;
        if (trcVar != null && (arrayList = trcVar.documents) != null) {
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
        HashMap hashMap = mn9.a;
        synchronized (mn9.class) {
            if (i != 0) {
                document2 = (TLRPC.Document) mn9.b.get(Long.valueOf(j));
            }
        }
        return document2;
    }

    public final void X4(hm0 hm0Var, f47 f47Var, String str, boolean z, int i, int i2, int i3) {
        IdentityHashMap identityHashMap = this.k4;
        rn9 rn9Var = (rn9) identityHashMap.remove(f47Var);
        if (rn9Var != null) {
            rn9Var.b();
        }
        rn9 rn9Var2 = new rn9(this.q3, str, z, i, i2, i3, new bm9(this, f47Var, hm0Var));
        identityHashMap.put(f47Var, rn9Var2);
        rn9Var2.d();
    }

    public final void Y1(hm0 hm0Var, ds6 ds6Var) {
        ?? r1;
        om9 om9Var;
        if (hm0Var != null && I3(hm0Var.b)) {
            String str = ds6Var.h;
            if (str == null) {
                str = ds6Var.I;
            }
            String str2 = str;
            if (!TextUtils.isEmpty(str2)) {
                dl9 dl9Var = this.U3;
                if (dl9Var != null) {
                    dl9Var.d();
                }
                f47 Z3 = Z3(ds6Var, str2);
                boolean c = nn9.c(ds6Var);
                if (!ds6Var.b && !c) {
                    r1 = new TLObject();
                } else {
                    r1 = new TLObject();
                }
                if (G3(hm0Var.b)) {
                    l3(hm0Var.b).add(r1);
                    ArrayList arrayList = hm0Var.h;
                    if (arrayList == null) {
                        arrayList = new ArrayList();
                        hm0Var.h = arrayList;
                    }
                    arrayList.add(Z3);
                } else {
                    f47 f47Var = hm0Var.g;
                    if (f47Var != null && f47Var.a != 0) {
                        jkc jkcVar = new jkc();
                        jkcVar.caption = hm0Var.b.caption;
                        gk4.p(jkcVar);
                        ArrayList<wjc> arrayList2 = new ArrayList<>();
                        jkcVar.items = arrayList2;
                        arrayList2.add(hm0Var.b);
                        jkcVar.items.add(r1);
                        ArrayList arrayList3 = new ArrayList();
                        hm0Var.h = arrayList3;
                        arrayList3.add(hm0Var.g);
                        hm0Var.h.add(Z3);
                        hm0Var.g = null;
                        hm0Var.b = jkcVar;
                    } else {
                        hm0Var.b = r1;
                        hm0Var.g = Z3;
                    }
                }
                this.j3.O(false);
                x4(hm0Var);
                if (c) {
                    W4(hm0Var, Z3, ds6Var);
                    om9Var = this;
                } else {
                    om9Var = this;
                    om9Var.X4(hm0Var, Z3, str2, ds6Var.b, ds6Var.F, ds6Var.G, ds6Var.E);
                }
                dl9 dl9Var2 = om9Var.U3;
                if (dl9Var2 != null) {
                    dl9Var2.h();
                }
                om9Var.s3.onContentChanged();
            }
        }
    }

    public final int Y2(int i, int i2) {
        while (i >= 0) {
            ArrayList arrayList = this.w3;
            if (i >= arrayList.size()) {
                break;
            }
            hm0 hm0Var = (hm0) arrayList.get(i);
            if (!hm0Var.i) {
                int i3 = -1;
                int i4 = 0;
                for (int i5 = 0; i5 < i; i5++) {
                    hm0 hm0Var2 = (hm0) arrayList.get(i5);
                    if (C3(hm0Var2)) {
                        i4++;
                        if (i3 == -1 && !((mkc) hm0Var2.b).open) {
                            i3 = i4;
                        }
                    } else if (hm0Var2.i) {
                        if (i3 != -1 && i4 == i3) {
                            i3 = -1;
                        }
                        i4--;
                    }
                }
                if (i3 == -1) {
                    wjc wjcVar = hm0Var.b;
                    if (!J3(wjcVar) || q3(wjcVar) || (wjcVar instanceof slc)) {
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

    public final Editable Y4(hm0 hm0Var) {
        View L1 = L1(hm0Var);
        if (L1 instanceof cq9) {
            return ((cq9) L1).getEditText().getText();
        }
        return cq9.z(hm0Var.b);
    }

    public final void Z1(trc trcVar) {
        ArrayList<wjc> arrayList;
        int indexOf;
        if (trcVar != null && (arrayList = trcVar.blocks) != null && !arrayList.isEmpty()) {
            dl9 dl9Var = this.U3;
            if (dl9Var != null) {
                dl9Var.d();
            }
            trc trcVar2 = this.v3;
            if (trcVar2 == null) {
                this.v3 = trcVar;
            } else {
                ArrayList<TLRPC.Photo> arrayList2 = trcVar.photos;
                if (arrayList2 != null) {
                    trcVar2.photos.addAll(arrayList2);
                }
                ArrayList<TLRPC.Document> arrayList3 = trcVar.documents;
                if (arrayList3 != null) {
                    this.v3.documents.addAll(arrayList3);
                }
            }
            ArrayList arrayList4 = new ArrayList();
            b3(arrayList4, trcVar.blocks, this.x3);
            if (!arrayList4.isEmpty()) {
                for (int i = 0; i < arrayList4.size(); i++) {
                    F4((hm0) arrayList4.get(i));
                }
                ArrayList arrayList5 = this.w3;
                int size = arrayList5.size();
                hm0 V2 = V2();
                if (V2 != null && (indexOf = arrayList5.indexOf(V2)) >= 0) {
                    wjc wjcVar = V2.b;
                    if ((wjcVar instanceof ilc) && cq9.y(wjcVar).isEmpty()) {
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
                dl9 dl9Var2 = this.U3;
                if (dl9Var2 != null) {
                    dl9Var2.h();
                }
                mm9 mm9Var = this.s3;
                if (mm9Var != null) {
                    mm9Var.onContentChanged();
                }
            }
        }
    }

    public final gk9 Z4(int i, int i2) {
        View L4 = L4(i);
        if (!(L4 instanceof tp9)) {
            return null;
        }
        return ((tp9) L4).n(i2);
    }

    public final hm0 a2(hm0 hm0Var, int i) {
        int i2;
        ArrayList arrayList = this.A4;
        int indexOf = arrayList.indexOf(hm0Var);
        if (indexOf >= 0 && (i2 = indexOf + i) >= 0 && i2 < arrayList.size()) {
            hm0 hm0Var2 = (hm0) arrayList.get(i2);
            if (hm0Var2.t != 0) {
                return hm0Var2;
            }
            return null;
        }
        return null;
    }

    public final void a3() {
        for (int i = 0; i < getChildCount(); i++) {
            View childAt = getChildAt(i);
            if (childAt instanceof cq9) {
                cq9 cq9Var = (cq9) childAt;
                cq9Var.f.L();
                cq9Var.h.L();
            } else if (childAt instanceof qj9) {
                ((qj9) childAt).getCaptionEditText().L();
            } else if (childAt instanceof vj9) {
                ((vj9) childAt).getEditText().L();
            }
        }
    }

    public final hm0 a4(int i, int i2) {
        while (i >= 0) {
            ArrayList arrayList = this.A4;
            if (i < arrayList.size()) {
                hm0 hm0Var = (hm0) arrayList.get(i);
                if (!hm0Var.i) {
                    if (hm0Var.t == 0) {
                        wjc wjcVar = hm0Var.b;
                        if (J3(wjcVar) && !q3(wjcVar) && !(wjcVar instanceof slc)) {
                        }
                    }
                    return hm0Var;
                }
                i += i2;
            } else {
                return null;
            }
        }
        return null;
    }

    public final boolean b2(int r21, int r22, int r23, int r24, java.lang.String[] r25) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.om9.b2(int, int, int, int, java.lang.String[]):boolean");
    }

    public final void b4() {
        int i = 0;
        while (true) {
            ArrayList arrayList = this.w3;
            if (i < arrayList.size()) {
                hm0 hm0Var = (hm0) arrayList.get(i);
                if (!hm0Var.k.isEmpty() && cq9.n(hm0Var.b)) {
                    long a = tj9.a();
                    urc i2 = cq9.i(hm0Var.b);
                    if (i2 != null && !(i2 instanceof isc)) {
                        this.x3.put(Long.valueOf(a), i2);
                    }
                    hm0Var.k.add(Long.valueOf(a));
                    ?? tLObject = new TLObject();
                    tLObject.text = hm0Var.b.text;
                    hm0Var.b = tLObject;
                }
                i++;
            } else {
                return;
            }
        }
    }

    public final void c2() {
        cq9 cq9Var;
        hm0 hm0Var;
        yl9 yl9Var;
        this.j3.T();
        for (int i = 0; i < getChildCount(); i++) {
            View childAt = getChildAt(i);
            if ((childAt instanceof cq9) && (hm0Var = (cq9Var = (cq9) childAt).y) != null && (yl9Var = cq9Var.H) != null) {
                cq9Var.d(hm0Var, yl9Var, cq9Var.I);
            }
        }
    }

    public final void c4(hm0 hm0Var) {
        ArrayList arrayList = this.w3;
        int indexOf = arrayList.indexOf(hm0Var);
        if (indexOf < 0) {
            return;
        }
        dl9 dl9Var = this.U3;
        if (dl9Var != null) {
            dl9Var.d();
        }
        hm0 hm0Var2 = new hm0(new TLObject(), 0, 0);
        hm0Var2.k.addAll(hm0Var.k);
        arrayList.add(indexOf + 1, hm0Var2);
        C4();
        this.j3.O(false);
        dl9 dl9Var2 = this.U3;
        if (dl9Var2 != null) {
            dl9Var2.h();
        }
        post(new kl9(this, hm0Var2, (byte) 24));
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
                    dl9 dl9Var = this.U3;
                    if (dl9Var != null) {
                        dl9Var.d();
                    }
                    if (M3(i, i2)) {
                        for (int i3 = i; i3 <= i2; i3++) {
                            hm0 hm0Var = (hm0) arrayList.get(i3);
                            boolean z2 = hm0Var.i;
                            ArrayList arrayList2 = hm0Var.k;
                            if (!z2 && !C3(hm0Var)) {
                                if (cq9.n(hm0Var.b)) {
                                    ?? tLObject = new TLObject();
                                    tLObject.text = hm0Var.b.text;
                                    hm0Var.b = tLObject;
                                } else if (!arrayList2.isEmpty()) {
                                    of4.w(1, arrayList2);
                                }
                            }
                        }
                    } else {
                        long a = tj9.a();
                        for (int i4 = i; i4 <= i2; i4++) {
                            hm0 hm0Var2 = (hm0) arrayList.get(i4);
                            boolean z3 = hm0Var2.i;
                            ArrayList arrayList3 = hm0Var2.k;
                            if (!z3 && !C3(hm0Var2)) {
                                if (cq9.n(hm0Var2.b)) {
                                    long a2 = tj9.a();
                                    urc i5 = cq9.i(hm0Var2.b);
                                    if (i5 != null && !(i5 instanceof isc)) {
                                        this.x3.put(Long.valueOf(a2), i5);
                                    }
                                    arrayList3.add(Long.valueOf(a2));
                                    ?? tLObject2 = new TLObject();
                                    tLObject2.text = hm0Var2.b.text;
                                    hm0Var2.b = tLObject2;
                                }
                                arrayList3.add(0, Long.valueOf(a));
                            }
                        }
                    }
                    C2();
                    b4();
                    C4();
                    cm9 cm9Var = this.y3;
                    if (cm9Var != null && cm9Var.w()) {
                        z = true;
                    } else {
                        z = false;
                    }
                    hm0 hm0Var3 = (hm0) arrayList.get(Math.max(0, Math.min(i, arrayList.size() - 1)));
                    hm0 hm0Var4 = (hm0) arrayList.get(Math.max(0, Math.min(i2, arrayList.size() - 1)));
                    this.j3.O(false);
                    dl9 dl9Var2 = this.U3;
                    if (dl9Var2 != null) {
                        dl9Var2.h();
                    }
                    if (z) {
                        post(new yy8(this, hm0Var3, hm0Var4, (byte) 10));
                    } else {
                        post(new kl9(this, hm0Var3, (byte) 16));
                    }
                }
            }
        }
    }

    public final boolean d2(int i, int i2) {
        cm9 cm9Var;
        ArrayList arrayList = this.Y3;
        if (arrayList != null && !arrayList.isEmpty()) {
            int max = Math.max(0, Math.min(i, i2));
            int max2 = Math.max(0, Math.max(i, i2));
            int[] U3 = U3(max);
            int[] U32 = U3(max2);
            hm0 hm0Var = (hm0) this.Y3.get(U3[0]);
            if (U3[0] != U32[0] && max != max2) {
                View L1 = L1(hm0Var);
                View L12 = L1(this.Y3.get(U32[0]));
                if ((L1 instanceof cq9) && (L12 instanceof cq9)) {
                    int i3 = 0;
                    while (true) {
                        ArrayList arrayList2 = this.w3;
                        int size = arrayList2.size();
                        cm9Var = this.y3;
                        if (i3 >= size) {
                            break;
                        }
                        cm9Var.W(i3, cq9.y(((hm0) arrayList2.get(i3)).b));
                        i3++;
                    }
                    cq9 cq9Var = (cq9) L1;
                    int length = cq9Var.getEditText().length();
                    if (U3[1] >= length) {
                        length = Math.max(0, length - 1);
                    }
                    if (!cm9Var.i0(cq9Var, 0, U3[1], length)) {
                        cq9Var.A();
                        return true;
                    }
                    cm9Var.a0(0, U32[1], (cq9) L12);
                    return true;
                }
            } else {
                View L13 = L1(hm0Var);
                if (L13 instanceof cq9) {
                    cq9 cq9Var2 = (cq9) L13;
                    cq9Var2.A();
                    gk9 editText = cq9Var2.getEditText();
                    int length2 = editText.length();
                    editText.setSelection(Math.min(U3[1], length2), Math.min(U32[1], length2));
                }
            }
            return false;
        }
        return true;
    }

    public final ArrayList d3(int i, int i2, int i3, boolean z) {
        ekc ekcVar;
        urc urcVar;
        boolean z2;
        om9 om9Var;
        int i4;
        int i5;
        om9 om9Var2;
        ArrayList arrayList = new ArrayList();
        int i6 = i;
        while (i6 < i2) {
            ArrayList arrayList2 = this.w3;
            hm0 hm0Var = (hm0) arrayList2.get(i6);
            boolean z3 = hm0Var.i;
            ArrayList arrayList3 = hm0Var.k;
            if (z3) {
                i6++;
            } else if (arrayList3.size() > i3) {
                Long l = (Long) arrayList3.get(i3);
                long longValue = l.longValue();
                int i7 = i6 + 1;
                while (i7 < i2) {
                    hm0 hm0Var2 = (hm0) arrayList2.get(i7);
                    if (hm0Var2.k.size() <= i3 || ((Long) hm0Var2.k.get(i3)).longValue() != longValue) {
                        break;
                    }
                    i7++;
                }
                ArrayList<wjc> d3 = this.d3(i6, i7, i3 + 1, true);
                if (d3.isEmpty()) {
                    ekcVar = null;
                } else {
                    urc urcVar2 = (urc) this.x3.get(l);
                    if (urcVar2 == null) {
                        urcVar2 = new urc();
                    }
                    if (d3.size() == 1 && (d3.get(0) instanceof ilc)) {
                        ?? tLObject = new TLObject();
                        if (d3.get(0).text != null) {
                            urcVar = d3.get(0).text;
                        } else {
                            urcVar = new urc();
                        }
                        tLObject.text = urcVar;
                        tLObject.caption_text = urcVar2;
                        ekcVar = tLObject;
                    } else {
                        ekcVar = new ekc();
                        ekcVar.blocks = d3;
                        ekcVar.caption_text = urcVar2;
                    }
                }
                if (ekcVar != null) {
                    arrayList.add(ekcVar);
                }
                i6 = i7;
            } else if (C3(hm0Var)) {
                mkc mkcVar = (mkc) hm0Var.b;
                if (mkcVar.title == null) {
                    mkcVar.title = new urc();
                }
                int V3 = this.V3(i6);
                mkcVar.blocks = this.d3(i6 + 1, Math.min(V3, i2), i3, true);
                arrayList.add(mkcVar);
                i6 = V3 + 1;
            } else {
                int i8 = hm0Var.c;
                if (i8 <= 0) {
                    O2(hm0Var, arrayList);
                    i6++;
                    i4 = i2;
                    i5 = i3;
                    om9Var2 = this;
                } else {
                    int[] iArr = {i6};
                    if (hm0Var.d > 0) {
                        z2 = true;
                        i4 = i2;
                        i5 = i3;
                        om9Var = this;
                    } else {
                        z2 = false;
                        om9Var = this;
                        i4 = i2;
                        i5 = i3;
                    }
                    wjc o2 = om9Var.o2(i6, i8, i4, i5, z2, iArr);
                    om9Var2 = om9Var;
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
                this = om9Var2;
                i2 = i4;
                i3 = i5;
            }
        }
        if (!z) {
            while (!arrayList.isEmpty() && E3((wjc) arrayList.get(0))) {
                arrayList.remove(0);
            }
            while (!arrayList.isEmpty() && E3((wjc) c50.g(1, arrayList))) {
                of4.w(1, arrayList);
            }
        }
        return arrayList;
    }

    public final boolean d4(defpackage.hm0 r18, boolean r19) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.om9.d4(hm0, boolean):boolean");
    }

    public final void d5(defpackage.hm0 r4, defpackage.wjc r5, int r6, int r7, boolean r8, boolean r9) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.om9.d5(hm0, wjc, int, int, boolean, boolean):void");
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        ArrayList arrayList;
        int i;
        Long l;
        hm0 hm0Var;
        View view;
        Long l2;
        int i2;
        int i3;
        ArrayList arrayList2;
        hm0 hm0Var2;
        hm0 hm0Var3;
        float f;
        hm0 hm0Var4;
        boolean z;
        hm0 hm0Var5;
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
                    hm0Var5 = (hm0) arrayList.get(U);
                } else {
                    hm0Var5 = null;
                }
                if (hm0Var5 != null) {
                    ArrayList arrayList3 = hm0Var5.k;
                    if (arrayList3.size() > i5) {
                        i5 = arrayList3.size();
                    }
                }
                i4++;
            }
            if (i5 != 0) {
                if (this.B4 == null) {
                    pf9 pf9Var = new pf9(this);
                    this.B4 = pf9Var;
                    pf9Var.a(null, null, null, this.r3, 1);
                    a8i.a(this.B4, this.r3);
                }
                int i6 = 0;
                while (i6 < i5) {
                    float f2 = 0.0f;
                    long j = 0;
                    int i7 = 0;
                    boolean z2 = false;
                    hm0 hm0Var6 = null;
                    hm0 hm0Var7 = null;
                    float f3 = 1.0f;
                    float f4 = 0.0f;
                    while (i7 <= childCount) {
                        if (i7 < childCount) {
                            View childAt = getChildAt(i7);
                            int U2 = RecyclerView.U(childAt);
                            if (U2 >= 0 && U2 < arrayList.size()) {
                                hm0Var = (hm0) arrayList.get(U2);
                            } else {
                                hm0Var = null;
                            }
                            if (hm0Var != null) {
                                ArrayList arrayList4 = hm0Var.k;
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
                            hm0Var = null;
                            view = null;
                        }
                        if (z2 && (l == null || l.longValue() != j)) {
                            int u4 = u4(i6, hm0Var6, true);
                            l2 = l;
                            int u42 = u4(i6, hm0Var7, false);
                            if (f4 - f2 <= pm.M(4.0f)) {
                                i2 = i6;
                                i3 = i5;
                                arrayList2 = arrayList;
                            } else {
                                int M = pm.M(16.0f) * i6;
                                i2 = i6;
                                int M2 = pm.M(16.0f) + M;
                                i3 = i5;
                                arrayList2 = arrayList;
                                int A = zo6.A(16.0f, getWidth(), M);
                                if (A - M2 > pm.M(8.0f)) {
                                    float floor = (float) Math.floor(oia.U0 / 3.0f);
                                    RectF rectF = pm.P;
                                    rectF.set(M2, u4 + f2, A, f4 - u42);
                                    hm0Var2 = hm0Var6;
                                    hm0Var3 = hm0Var7;
                                    this.B4.c(floor, floor, floor, f3, canvas, rectF);
                                    f = f3;
                                    this.B4.f(canvas, rectF, f);
                                    z2 = false;
                                }
                            }
                            hm0Var2 = hm0Var6;
                            hm0Var3 = hm0Var7;
                            f = f3;
                            z2 = false;
                        } else {
                            l2 = l;
                            i2 = i6;
                            i3 = i5;
                            arrayList2 = arrayList;
                            hm0Var2 = hm0Var6;
                            hm0Var3 = hm0Var7;
                            f = f3;
                        }
                        if (view != null && l2 != null) {
                            if (!z2) {
                                j = l2.longValue();
                                f2 = Float.MAX_VALUE;
                                f4 = -3.4028235E38f;
                                hm0Var4 = hm0Var;
                                z = true;
                                f = 1.0f;
                            } else {
                                hm0Var4 = hm0Var2;
                                z = z2;
                            }
                            if (hm0Var != null && hm0Var == this.d4) {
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
                            hm0Var7 = hm0Var;
                        } else {
                            hm0Var7 = hm0Var3;
                            f3 = f;
                            hm0Var4 = hm0Var2;
                        }
                        i7++;
                        hm0Var6 = hm0Var4;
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
                hm0 hm0Var = (hm0) arrayList6.get(i8);
                ArrayList arrayList7 = hm0Var.j;
                ArrayList arrayList8 = hm0Var.k;
                arrayList7.clear();
                int i9 = 1;
                if (hm0Var.i) {
                    if (!arrayList.isEmpty()) {
                        of4.w(1, arrayList);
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
                        arrayList7.add((tj9) arrayList.get(i11));
                    }
                    int max = Math.max(i7, hm0Var.c);
                    if (max == 0) {
                        arrayList2.clear();
                        arrayList3.clear();
                        arrayList4.clear();
                        arrayList5.clear();
                    } else {
                        if (hm0Var.d > 0) {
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
                                arrayList2.add(Long.valueOf(tj9.a()));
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
                                if (((Long) arrayList5.get(i13)).longValue() != 0 && J3(hm0Var.b)) {
                                    ((Integer) arrayList4.get(i13)).getClass();
                                    ((Long) arrayList5.get(i13)).getClass();
                                } else {
                                    arrayList4.set(i13, Integer.valueOf(((Integer) arrayList4.get(i13)).intValue() + 1));
                                    arrayList5.set(i13, Long.valueOf(hm0Var.a));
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
                    if (C3(hm0Var)) {
                        boolean z2 = ((mkc) hm0Var.b).open;
                        tj9.a();
                        arrayList.add(new Object());
                        arrayList2.clear();
                        arrayList3.clear();
                        arrayList4.clear();
                        arrayList5.clear();
                    }
                    if (cq9.n(hm0Var.b)) {
                        tj9.a();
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

    public final boolean e4(defpackage.hm0 r5, boolean r6) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.om9.e4(hm0, boolean):boolean");
    }

    public final boolean e5() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.om9.e5():boolean");
    }

    public final void f2(z77 z77Var) {
        TLRPC.Document I0;
        String str;
        if (z77Var != null && (I0 = z77Var.I0()) != null) {
            dl9 dl9Var = this.U3;
            if (dl9Var != null) {
                dl9Var.d();
            }
            ?? tLObject = new TLObject();
            boolean z = false;
            hm0 hm0Var = new hm0(tLObject, 0, 0);
            f47 f47Var = new f47();
            hm0Var.g = f47Var;
            f47Var.c = true;
            long j = I0.id;
            if (j == 0 || I0.dc_id == 0 || I0.access_hash == 0) {
                z = true;
            }
            if (z) {
                fac facVar = z77Var.k;
                if (facVar != null) {
                    str = facVar.attachPath;
                } else {
                    str = null;
                }
                if (TextUtils.isEmpty(str)) {
                    return;
                }
                f47 f47Var2 = hm0Var.g;
                f47Var2.i = I0;
                f47Var2.e = str;
                f47Var2.a = (byte) 1;
                f47Var2.f = 0.0f;
            } else {
                f47Var.h = I0;
                f47Var.i = I0;
                f47Var.a = (byte) 2;
                tLObject.audio_id = j;
            }
            z3(hm0Var);
            if (z) {
                f47 f47Var3 = hm0Var.g;
                String str2 = f47Var3.e;
                IdentityHashMap identityHashMap = this.k4;
                rn9 rn9Var = (rn9) identityHashMap.remove(f47Var3);
                if (rn9Var != null) {
                    rn9Var.b();
                }
                rn9 rn9Var2 = new rn9(this.q3, str2, I0, new am9(this, f47Var3, hm0Var));
                identityHashMap.put(f47Var3, rn9Var2);
                rn9Var2.d();
            }
            dl9 dl9Var2 = this.U3;
            if (dl9Var2 != null) {
                dl9Var2.h();
            }
            this.s3.onContentChanged();
        }
    }

    public final boolean f3() {
        hm0 hm0Var;
        ArrayList arrayList = this.w3;
        if (arrayList.isEmpty()) {
            hm0Var = null;
        } else {
            hm0Var = (hm0) c50.g(1, arrayList);
        }
        if (hm0Var != null && !J3(hm0Var.b) && !hm0Var.i && !C3(hm0Var) && !P2(hm0Var.b)) {
            if (!(L1(hm0Var) instanceof cq9)) {
                return false;
            }
            j3(hm0Var);
            return true;
        }
        dl9 dl9Var = this.U3;
        if (dl9Var != null) {
            dl9Var.d();
        }
        hm0 hm0Var2 = new hm0(new TLObject(), 0, 0);
        arrayList.add(hm0Var2);
        this.j3.O(false);
        dl9 dl9Var2 = this.U3;
        if (dl9Var2 != null) {
            dl9Var2.h();
        }
        post(new kl9(this, hm0Var2, (byte) 19));
        return true;
    }

    public final void f4() {
        if (this.T3) {
            return;
        }
        dl9 dl9Var = this.U3;
        if (dl9Var != null) {
            dl9Var.h();
        }
        this.s3.w();
        y4();
    }

    public final boolean f5(android.view.View r10, float r11, float r12) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.om9.f5(android.view.View, float, float):boolean");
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
            ?? tLObject = new TLObject();
            tLObject.file_name = name;
            tL_document.attributes.add(tLObject);
            h2(tL_document, str);
        }
    }

    public final void g3(hm0 hm0Var, boolean z) {
        int i;
        View L1 = L1(hm0Var);
        if (L1 instanceof np9) {
            gk9 gk9Var = ((np9) L1).r;
            gk9Var.P();
            if (z) {
                i = gk9Var.length();
            } else {
                i = 0;
            }
            gk9Var.setSelection(i);
            return;
        }
        h3(hm0Var, z);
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
        gk9 Z4;
        int length5;
        int y5;
        int w5;
        boolean Q3 = Q3();
        cm9 cm9Var = this.y3;
        if (Q3) {
            int i = cm9Var.p0;
            int i2 = cm9Var.q0;
            if (i2 == cm9Var.t0 && (Z4 = Z4(i, i2)) != null && (y5 = dd8.y(cm9Var.r0, cm9Var.u0, (length5 = Z4.length()), 0)) < (w5 = dd8.w(cm9Var.r0, cm9Var.u0, length5, 0))) {
                dl9 dl9Var = this.U3;
                if (dl9Var != null) {
                    dl9Var.d();
                }
                if (eq9.h(Z4.getText(), y5, w5)) {
                    eq9.n(Z4.getText(), y5, w5);
                    Z4.f();
                    p4(i, i2);
                    dl9 dl9Var2 = this.U3;
                    if (dl9Var2 != null) {
                        dl9Var2.h();
                    }
                    y4();
                }
                Z4.Y1 = y5;
                Z4.Z1 = w5;
                Z4.D();
            }
        } else if (D3()) {
            int i3 = cm9Var.p0;
            gk9 N2 = N2(i3);
            if (N2 != null && (y4 = dd8.y(cm9Var.r0, cm9Var.u0, (length4 = N2.length()), 0)) < (w4 = dd8.w(cm9Var.r0, cm9Var.u0, length4, 0))) {
                dl9 dl9Var3 = this.U3;
                if (dl9Var3 != null) {
                    dl9Var3.d();
                }
                if (eq9.h(N2.getText(), y4, w4)) {
                    eq9.n(N2.getText(), y4, w4);
                    N2.f();
                    n4(i3);
                    dl9 dl9Var4 = this.U3;
                    if (dl9Var4 != null) {
                        dl9Var4.h();
                    }
                    y4();
                }
                N2.Y1 = y4;
                N2.Z1 = w4;
                N2.D();
            }
        } else if (B3()) {
            int i4 = cm9Var.p0;
            gk9 x2 = x2(i4);
            if (x2 != null && (y3 = dd8.y(cm9Var.r0, cm9Var.u0, (length3 = x2.length()), 0)) < (w3 = dd8.w(cm9Var.r0, cm9Var.u0, length3, 0))) {
                dl9 dl9Var5 = this.U3;
                if (dl9Var5 != null) {
                    dl9Var5.d();
                }
                if (eq9.h(x2.getText(), y3, w3)) {
                    eq9.n(x2.getText(), y3, w3);
                    x2.f();
                    m4(i4);
                    dl9 dl9Var6 = this.U3;
                    if (dl9Var6 != null) {
                        dl9Var6.h();
                    }
                    y4();
                }
                x2.Y1 = y3;
                x2.Z1 = w3;
                x2.D();
            }
        } else if (L3()) {
            int i5 = cm9Var.p0;
            gk9 t4 = t4(i5);
            if (t4 != null && (y2 = dd8.y(cm9Var.r0, cm9Var.u0, (length2 = t4.length()), 0)) < (w2 = dd8.w(cm9Var.r0, cm9Var.u0, length2, 0))) {
                dl9 dl9Var7 = this.U3;
                if (dl9Var7 != null) {
                    dl9Var7.d();
                }
                if (eq9.h(t4.getText(), y2, w2)) {
                    eq9.n(t4.getText(), y2, w2);
                    t4.f();
                    o4(i5);
                    dl9 dl9Var8 = this.U3;
                    if (dl9Var8 != null) {
                        dl9Var8.h();
                    }
                    y4();
                }
                t4.Y1 = y2;
                t4.Z1 = w2;
                t4.D();
            }
        } else {
            cq9 R4 = R4();
            if (R4 == null || (y = dd8.y(cm9Var.r0, cm9Var.u0, (length = R4.getEditText().length()), 0)) >= (w = dd8.w(cm9Var.r0, cm9Var.u0, length, 0))) {
                return;
            }
            dl9 dl9Var9 = this.U3;
            if (dl9Var9 != null) {
                dl9Var9.d();
            }
            if (eq9.h(R4.getEditText().getText(), y, w)) {
                eq9.n(R4.getEditText().getText(), y, w);
                R4.getEditText().f();
                R4.w();
                dl9 dl9Var10 = this.U3;
                if (dl9Var10 != null) {
                    dl9Var10.h();
                }
                y4();
            }
            gk9 editText = R4.getEditText();
            editText.Y1 = y;
            editText.Z1 = w;
            R4.getEditText().D();
        }
    }

    public final void g5(hm0 hm0Var, wjc wjcVar, int i, int i2, boolean z, boolean z2) {
        Editable z3;
        if (hm0Var == null) {
            hm0Var = j5();
        }
        hm0 hm0Var2 = hm0Var;
        if (hm0Var2 != null && wjcVar != null) {
            ArrayList arrayList = this.w3;
            if (arrayList.indexOf(hm0Var2) >= 0 && !C3(hm0Var2) && !hm0Var2.i) {
                wjc wjcVar2 = hm0Var2.b;
                if (wjcVar != wjcVar2 && F3(wjcVar2) && F3(wjcVar)) {
                    cq9 z22 = z2(arrayList.indexOf(hm0Var2));
                    if (z22 != null) {
                        z3 = z22.getEditText().getText();
                    } else {
                        z3 = cq9.z(hm0Var2.b);
                    }
                    cq9.b(wjcVar, z3);
                    urc i3 = cq9.i(hm0Var2.b);
                    if (i3 != null && cq9.i(wjcVar) != null) {
                        if (wjcVar instanceof dkc) {
                            ((dkc) wjcVar).caption_text = i3;
                        } else if (wjcVar instanceof mlc) {
                            ((mlc) wjcVar).caption_text = i3;
                        }
                    }
                }
                d5(hm0Var2, wjcVar, i, i2, z, z2);
            }
        }
    }

    public gk9 getFocusedEditTextOrNull() {
        View findFocus = findFocus();
        if (findFocus instanceof gk9) {
            return (gk9) findFocus;
        }
        return null;
    }

    public dn9 getMapDelegate() {
        return this.o4;
    }

    public View getOverlayView() {
        return this.z3;
    }

    public ate getTextSelectionHelper() {
        return this.y3;
    }

    public final void h2(TLRPC.Document document, String str) {
        if (document != null) {
            dl9 dl9Var = this.U3;
            if (dl9Var != null) {
                dl9Var.d();
            }
            ?? tLObject = new TLObject();
            boolean z = false;
            hm0 hm0Var = new hm0(tLObject, 0, 0);
            f47 f47Var = new f47();
            hm0Var.g = f47Var;
            f47Var.d = true;
            long j = document.id;
            if (j == 0 || document.dc_id == 0 || document.access_hash == 0) {
                z = true;
            }
            if (z) {
                if (!TextUtils.isEmpty(str) && vp1.u(str)) {
                    f47 f47Var2 = hm0Var.g;
                    f47Var2.h = document;
                    f47Var2.e = str;
                    f47Var2.a = (byte) 1;
                    f47Var2.f = 0.0f;
                } else {
                    return;
                }
            } else {
                f47Var.h = document;
                f47Var.a = (byte) 2;
                tLObject.document_id = j;
            }
            z3(hm0Var);
            if (z) {
                f47 f47Var3 = hm0Var.g;
                IdentityHashMap identityHashMap = this.k4;
                rn9 rn9Var = (rn9) identityHashMap.remove(f47Var3);
                if (rn9Var != null) {
                    rn9Var.b();
                }
                rn9 rn9Var2 = new rn9(this.q3, str, document, new zl9(this, f47Var3, hm0Var, str));
                identityHashMap.put(f47Var3, rn9Var2);
                rn9Var2.d();
            }
            dl9 dl9Var2 = this.U3;
            if (dl9Var2 != null) {
                dl9Var2.h();
            }
            this.s3.onContentChanged();
        }
    }

    public final void h3(hm0 hm0Var, boolean z) {
        View L1 = L1(hm0Var);
        if (L1 instanceof tp9) {
            tp9 tp9Var = (tp9) L1;
            gk9 gk9Var = tp9Var.r;
            gqe gqeVar = tp9Var.J;
            if (gqeVar != null) {
                if (!z) {
                    gk9Var.P();
                    gk9Var.setSelection(0);
                    return;
                } else if (!gqeVar.g.isEmpty()) {
                    wp9 m = tp9Var.w.m((kmc) c50.g(1, tp9Var.J.g));
                    if (m != null) {
                        gk9 gk9Var2 = m.a;
                        gk9Var2.P();
                        gk9Var2.setSelection(gk9Var2.length());
                        return;
                    }
                    return;
                } else {
                    return;
                }
            }
            return;
        }
        if (z && (L1 instanceof cq9)) {
            cq9 cq9Var = (cq9) L1;
            if (cq9Var.l()) {
                cq9Var.g();
                return;
            }
        }
        gk9 X3 = X3(L1);
        if (X3 == null) {
            i3(hm0Var);
            return;
        }
        X3.P();
        if (z) {
            X3.setSelection(X3.length());
        }
    }

    public final void h4(int i) {
        int i2;
        dl9 dl9Var;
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
        dl9 dl9Var2;
        int i10;
        int i11;
        int i12;
        cm9 cm9Var = this.y3;
        if (cm9Var != null && cm9Var.w()) {
            boolean Q3 = Q3();
            mm9 mm9Var = this.s3;
            int i13 = 0;
            if (Q3) {
                int i14 = cm9Var.p0;
                int i15 = cm9Var.q0;
                int i16 = cm9Var.t0;
                int i17 = cm9Var.r0;
                int i18 = cm9Var.u0;
                boolean P3 = P3(i, i14, i15, i17, i16, i18);
                if (!P3) {
                    i9 = B2(i);
                } else {
                    i9 = 0;
                }
                dl9 dl9Var3 = this.U3;
                if (dl9Var3 != null) {
                    dl9Var3.d();
                }
                this.T3 = true;
                int i19 = i15;
                boolean z5 = false;
                while (i19 <= i16) {
                    gk9 Z4 = Z4(i14, i19);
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
                if (z5 && (dl9Var2 = this.U3) != null) {
                    dl9Var2.h();
                }
                mm9Var.w();
                if (z5) {
                    y4();
                }
            } else if (D3()) {
                int i21 = cm9Var.p0;
                gk9 N2 = N2(i21);
                if (N2 != null && (y3 = dd8.y(cm9Var.r0, cm9Var.u0, (length3 = N2.length()), 0)) < (w3 = dd8.w(cm9Var.r0, cm9Var.u0, length3, 0))) {
                    if ((N2.c(y3, w3) & i) == 0) {
                        z4 = true;
                    } else {
                        z4 = false;
                    }
                    dl9 dl9Var4 = this.U3;
                    if (dl9Var4 != null) {
                        dl9Var4.d();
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
                    dl9 dl9Var5 = this.U3;
                    if (dl9Var5 != null) {
                        dl9Var5.h();
                    }
                    mm9Var.w();
                    y4();
                }
            } else if (B3()) {
                int i22 = cm9Var.p0;
                gk9 x2 = x2(i22);
                if (x2 != null && (y2 = dd8.y(cm9Var.r0, cm9Var.u0, (length2 = x2.length()), 0)) < (w2 = dd8.w(cm9Var.r0, cm9Var.u0, length2, 0))) {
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
                    dl9 dl9Var6 = this.U3;
                    if (dl9Var6 != null) {
                        dl9Var6.d();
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
                    dl9 dl9Var7 = this.U3;
                    if (dl9Var7 != null) {
                        dl9Var7.h();
                    }
                    mm9Var.w();
                    y4();
                }
            } else {
                boolean L3 = L3();
                int i23 = cm9Var.p0;
                if (L3) {
                    gk9 t4 = t4(i23);
                    if (t4 != null && (y = dd8.y(cm9Var.r0, cm9Var.u0, (length = t4.length()), 0)) < (w = dd8.w(cm9Var.r0, cm9Var.u0, length, 0))) {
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
                        dl9 dl9Var8 = this.U3;
                        if (dl9Var8 != null) {
                            dl9Var8.d();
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
                        dl9 dl9Var9 = this.U3;
                        if (dl9Var9 != null) {
                            dl9Var9.h();
                        }
                        mm9Var.w();
                        y4();
                        return;
                    }
                    return;
                }
                int i24 = cm9Var.s0;
                int i25 = cm9Var.r0;
                int i26 = cm9Var.u0;
                if (i23 >= 0 && i24 >= 0 && i24 >= i23 && i24 < this.A4.size()) {
                    int i27 = i;
                    boolean O3 = O3(i27, i23, i25, i24, i26);
                    boolean z6 = !O3;
                    if (!O3) {
                        i2 = B2(i27);
                    } else {
                        i2 = 0;
                    }
                    dl9 dl9Var10 = this.U3;
                    if (dl9Var10 != null) {
                        dl9Var10.d();
                    }
                    this.T3 = true;
                    boolean z7 = false;
                    int i28 = i23;
                    while (i28 <= i24) {
                        hm0 J4 = J4(i28);
                        if (J4 != null) {
                            wjc wjcVar = J4.b;
                            if (F3(wjcVar) && !(wjcVar instanceof llc)) {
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
                                    cq9 z22 = z2(i28);
                                    if (z22 != null) {
                                        ro4 styleDelegate = z22.getStyleDelegate();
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
                                        SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder(cq9.z(J4.b));
                                        if (!O3 && i2 != 0) {
                                            i3 = i2;
                                            i6 = max3;
                                            eq9.o(spannableStringBuilder2, i6, max4, i3, false, null);
                                            spannableStringBuilder = spannableStringBuilder2;
                                        } else {
                                            i3 = i2;
                                            spannableStringBuilder = spannableStringBuilder2;
                                            i6 = max3;
                                        }
                                        eq9.o(spannableStringBuilder, i6, max4, i27, z6, null);
                                        cq9.b(J4.b, spannableStringBuilder);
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
                    if (z8 && (dl9Var = this.U3) != null) {
                        dl9Var.h();
                    }
                    mm9Var.w();
                    if (z8) {
                        y4();
                    }
                }
            }
        }
    }

    public final void h5(hm0 hm0Var, wjc wjcVar) {
        if (hm0Var == null) {
            hm0Var = j5();
        }
        hm0 hm0Var2 = hm0Var;
        if (hm0Var2 == null) {
            return;
        }
        g5(hm0Var2, wjcVar, hm0Var2.c, hm0Var2.d, hm0Var2.e, hm0Var2.f);
    }

    public final void i2(Uri uri) {
        boolean contains;
        if (uri != null) {
            hm0 hm0Var = this.m4;
            String str = null;
            this.m4 = null;
            Context context = getContext();
            if (context == null) {
                return;
            }
            try {
                str = context.getContentResolver().getType(uri);
            } catch (Exception e) {
                qe4.g(e, true);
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
            Utilities.e.b(new j75(this, uri, z, str2, i, hm0Var));
        }
    }

    public final void i3(hm0 hm0Var) {
        View L1 = L1(hm0Var);
        if (L1 instanceof cq9) {
            ((cq9) L1).A();
        } else if (L1 instanceof vj9) {
            ((vj9) L1).d.P();
        }
    }

    public final void i4(android.view.View r11) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.om9.i4(android.view.View):void");
    }

    public final void i5(hm0 hm0Var, int i) {
        int i2;
        boolean z;
        boolean z2;
        if (hm0Var == null) {
            hm0Var = j5();
        }
        hm0 hm0Var2 = hm0Var;
        if (hm0Var2 == null) {
            return;
        }
        if (i == 0) {
            g5(hm0Var2, hm0Var2.b, 0, 0, false, false);
            return;
        }
        int max = Math.max(1, hm0Var2.c);
        if (i == 2) {
            i2 = Math.max(1, hm0Var2.d);
        } else {
            i2 = 0;
        }
        if (i == 3) {
            z = true;
        } else {
            z = false;
        }
        wjc wjcVar = hm0Var2.b;
        boolean z3 = wjcVar instanceof ilc;
        wjc wjcVar2 = wjcVar;
        if (!z3) {
            wjcVar2 = new TLObject();
        }
        if (z && hm0Var2.f) {
            z2 = true;
        } else {
            z2 = false;
        }
        g5(hm0Var2, wjcVar2, max, i2, z, z2);
    }

    public final void j2(ds6 ds6Var) {
        ?? r1;
        om9 om9Var;
        String str = ds6Var.h;
        if (str == null) {
            str = ds6Var.I;
        }
        String str2 = str;
        if (TextUtils.isEmpty(str2)) {
            return;
        }
        dl9 dl9Var = this.U3;
        if (dl9Var != null) {
            dl9Var.d();
        }
        boolean c = nn9.c(ds6Var);
        if (!ds6Var.b && !c) {
            r1 = new TLObject();
        } else {
            r1 = new TLObject();
        }
        hm0 hm0Var = new hm0(r1, 0, 0);
        hm0Var.g = Z3(ds6Var, str2);
        z3(hm0Var);
        f47 f47Var = hm0Var.g;
        if (c) {
            W4(hm0Var, f47Var, ds6Var);
            om9Var = this;
        } else {
            om9Var = this;
            om9Var.X4(hm0Var, f47Var, str2, ds6Var.b, ds6Var.F, ds6Var.G, ds6Var.E);
        }
        dl9 dl9Var2 = om9Var.U3;
        if (dl9Var2 != null) {
            dl9Var2.h();
        }
        om9Var.s3.onContentChanged();
    }

    public final void j3(hm0 hm0Var) {
        View L1 = L1(hm0Var);
        if (L1 instanceof cq9) {
            cq9 cq9Var = (cq9) L1;
            cq9Var.A();
            gk9 editText = cq9Var.getEditText();
            editText.setSelection(editText.length());
        } else if (L1 instanceof vj9) {
            vj9 vj9Var = (vj9) L1;
            vj9Var.d.P();
            gk9 editText2 = vj9Var.getEditText();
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
        gk9 Z4;
        int length5;
        int y5;
        int w5;
        boolean Q3 = Q3();
        mm9 mm9Var = this.s3;
        cm9 cm9Var = this.y3;
        if (Q3) {
            int i = cm9Var.p0;
            int i2 = cm9Var.q0;
            if (i2 == cm9Var.t0 && (Z4 = Z4(i, i2)) != null && (y5 = dd8.y(cm9Var.r0, cm9Var.u0, (length5 = Z4.length()), 0)) < (w5 = dd8.w(cm9Var.r0, cm9Var.u0, length5, 0))) {
                boolean h = eq9.h(Z4.getText(), y5, w5);
                dl9 dl9Var = this.U3;
                if (h) {
                    if (dl9Var != null) {
                        dl9Var.d();
                    }
                    eq9.n(Z4.getText(), y5, w5);
                    Z4.f();
                    p4(i, i2);
                    dl9 dl9Var2 = this.U3;
                    if (dl9Var2 != null) {
                        dl9Var2.h();
                    }
                    mm9Var.w();
                    y4();
                    return;
                }
                if (dl9Var != null) {
                    dl9Var.d();
                }
                if (eq9.g(Z4.getText(), y5, w5)) {
                    eq9.m(Z4.getText(), y5, w5);
                    Z4.f();
                    p4(i, i2);
                    dl9 dl9Var3 = this.U3;
                    if (dl9Var3 != null) {
                        dl9Var3.h();
                    }
                    y4();
                }
                Z4.Y1 = y5;
                Z4.Z1 = w5;
                t3(false);
                P4(Z4);
            }
        } else if (D3()) {
            int i3 = cm9Var.p0;
            gk9 N2 = N2(i3);
            if (N2 != null && (y4 = dd8.y(cm9Var.r0, cm9Var.u0, (length4 = N2.length()), 0)) < (w4 = dd8.w(cm9Var.r0, cm9Var.u0, length4, 0))) {
                boolean h2 = eq9.h(N2.getText(), y4, w4);
                dl9 dl9Var4 = this.U3;
                if (h2) {
                    if (dl9Var4 != null) {
                        dl9Var4.d();
                    }
                    eq9.n(N2.getText(), y4, w4);
                    N2.f();
                    n4(i3);
                    dl9 dl9Var5 = this.U3;
                    if (dl9Var5 != null) {
                        dl9Var5.h();
                    }
                    mm9Var.w();
                    y4();
                    return;
                }
                if (dl9Var4 != null) {
                    dl9Var4.d();
                }
                if (eq9.g(N2.getText(), y4, w4)) {
                    eq9.m(N2.getText(), y4, w4);
                    N2.f();
                    n4(i3);
                    dl9 dl9Var6 = this.U3;
                    if (dl9Var6 != null) {
                        dl9Var6.h();
                    }
                    y4();
                }
                N2.Y1 = y4;
                N2.Z1 = w4;
                t3(false);
                P4(N2);
            }
        } else if (B3()) {
            int i4 = cm9Var.p0;
            gk9 x2 = x2(i4);
            if (x2 != null && (y3 = dd8.y(cm9Var.r0, cm9Var.u0, (length3 = x2.length()), 0)) < (w3 = dd8.w(cm9Var.r0, cm9Var.u0, length3, 0))) {
                boolean h3 = eq9.h(x2.getText(), y3, w3);
                dl9 dl9Var7 = this.U3;
                if (h3) {
                    if (dl9Var7 != null) {
                        dl9Var7.d();
                    }
                    eq9.n(x2.getText(), y3, w3);
                    x2.f();
                    m4(i4);
                    dl9 dl9Var8 = this.U3;
                    if (dl9Var8 != null) {
                        dl9Var8.h();
                    }
                    mm9Var.w();
                    y4();
                    return;
                }
                if (dl9Var7 != null) {
                    dl9Var7.d();
                }
                if (eq9.g(x2.getText(), y3, w3)) {
                    eq9.m(x2.getText(), y3, w3);
                    x2.f();
                    m4(i4);
                    dl9 dl9Var9 = this.U3;
                    if (dl9Var9 != null) {
                        dl9Var9.h();
                    }
                    y4();
                }
                x2.Y1 = y3;
                x2.Z1 = w3;
                t3(false);
                P4(x2);
            }
        } else if (L3()) {
            int i5 = cm9Var.p0;
            gk9 t4 = t4(i5);
            if (t4 != null && (y2 = dd8.y(cm9Var.r0, cm9Var.u0, (length2 = t4.length()), 0)) < (w2 = dd8.w(cm9Var.r0, cm9Var.u0, length2, 0))) {
                boolean h4 = eq9.h(t4.getText(), y2, w2);
                dl9 dl9Var10 = this.U3;
                if (h4) {
                    if (dl9Var10 != null) {
                        dl9Var10.d();
                    }
                    eq9.n(t4.getText(), y2, w2);
                    t4.f();
                    o4(i5);
                    dl9 dl9Var11 = this.U3;
                    if (dl9Var11 != null) {
                        dl9Var11.h();
                    }
                    mm9Var.w();
                    y4();
                    return;
                }
                if (dl9Var10 != null) {
                    dl9Var10.d();
                }
                if (eq9.g(t4.getText(), y2, w2)) {
                    eq9.m(t4.getText(), y2, w2);
                    t4.f();
                    o4(i5);
                    dl9 dl9Var12 = this.U3;
                    if (dl9Var12 != null) {
                        dl9Var12.h();
                    }
                    y4();
                }
                t4.Y1 = y2;
                t4.Z1 = w2;
                t3(false);
                P4(t4);
            }
        } else {
            cq9 R4 = R4();
            if (R4 == null || (y = dd8.y(cm9Var.r0, cm9Var.u0, (length = R4.getEditText().length()), 0)) >= (w = dd8.w(cm9Var.r0, cm9Var.u0, length, 0))) {
                return;
            }
            boolean h5 = eq9.h(R4.getEditText().getText(), y, w);
            dl9 dl9Var13 = this.U3;
            if (h5) {
                if (dl9Var13 != null) {
                    dl9Var13.d();
                }
                eq9.n(R4.getEditText().getText(), y, w);
                R4.getEditText().f();
                R4.w();
                dl9 dl9Var14 = this.U3;
                if (dl9Var14 != null) {
                    dl9Var14.h();
                }
                mm9Var.w();
                y4();
                return;
            }
            if (dl9Var13 != null) {
                dl9Var13.d();
            }
            if (eq9.g(R4.getEditText().getText(), y, w)) {
                eq9.m(R4.getEditText().getText(), y, w);
                R4.getEditText().f();
                R4.w();
                dl9 dl9Var15 = this.U3;
                if (dl9Var15 != null) {
                    dl9Var15.h();
                }
                y4();
            }
            gk9 editText = R4.getEditText();
            editText.Y1 = y;
            editText.Z1 = w;
            t3(false);
            P4(R4.getEditText());
        }
    }

    public final hm0 j5() {
        cm9 cm9Var;
        int i;
        hm0 V2 = V2();
        if (V2 == null && (cm9Var = this.y3) != null && cm9Var.w() && (i = cm9Var.p0) == cm9Var.s0) {
            return J4(i);
        }
        return V2;
    }

    public final void k2(tp9 tp9Var) {
        tp9 tp9Var2 = this.t4;
        if (tp9Var2 != null && tp9Var2 != tp9Var) {
            LinkedHashSet linkedHashSet = tp9Var2.L;
            if (!linkedHashSet.isEmpty()) {
                linkedHashSet.clear();
                tp9Var2.w.invalidate();
                tp9Var2.v();
            }
        }
        this.t4 = tp9Var;
        this.N3 = false;
        this.w4 = -1;
        this.v4 = -1;
        tp9Var.setCellSelectionListener(this.x4);
        cm9 cm9Var = this.y3;
        if (cm9Var != null && cm9Var.w()) {
            cm9Var.e(false);
        }
        setEditTextsLocked(true);
    }

    public final void k3(hm0 hm0Var) {
        View L1 = L1(hm0Var);
        if (L1 instanceof cq9) {
            cq9 cq9Var = (cq9) L1;
            cq9Var.A();
            cq9Var.getEditText().setSelection(0);
        } else if (L1 instanceof vj9) {
            vj9 vj9Var = (vj9) L1;
            vj9Var.d.P();
            vj9Var.getEditText().setSelection(0);
        }
    }

    public final void k4() {
        gk9 editText;
        Runnable gl9Var;
        int length;
        final int y;
        final int w;
        cm9 cm9Var = this.y3;
        if (cm9Var != null && cm9Var.w()) {
            if (Q3()) {
                int i = cm9Var.p0;
                int i2 = cm9Var.q0;
                if (i2 == cm9Var.t0) {
                    editText = Z4(i, i2);
                    gl9Var = new nl9(this, i, i2, (byte) 1);
                } else {
                    return;
                }
            } else if (D3()) {
                int i3 = cm9Var.p0;
                editText = N2(i3);
                gl9Var = new fl9(this, i3, (byte) 0);
            } else if (B3()) {
                int i4 = cm9Var.p0;
                editText = x2(i4);
                gl9Var = new fl9(this, i4, (byte) 1);
            } else if (L3()) {
                int i5 = cm9Var.p0;
                editText = t4(i5);
                gl9Var = new fl9(this, i5, (byte) 2);
            } else {
                cq9 R4 = R4();
                if (R4 != null) {
                    editText = R4.getEditText();
                    gl9Var = new gl9(R4, (byte) 0);
                } else {
                    return;
                }
            }
            final gk9 gk9Var = editText;
            final Runnable runnable = gl9Var;
            if (gk9Var != null && (y = dd8.y(cm9Var.r0, cm9Var.u0, (length = gk9Var.length()), 0)) <= (w = dd8.w(cm9Var.r0, cm9Var.u0, length, 0))) {
                Editable text = gk9Var.getText();
                int i6 = tp6.h;
                String str = null;
                if (text != null) {
                    tp6[] tp6VarArr = (tp6[]) text.getSpans(y, w, tp6.class);
                    if (tp6VarArr.length > 0) {
                        str = tp6VarArr[0].a;
                    }
                }
                if (str == null) {
                    str = gk9Var.getText().subSequence(y, w).toString();
                }
                final float M = pm.M(oia.S0 + 4);
                int i7 = ave.A6;
                wue wueVar = this.r3;
                final int u0 = ave.u0(i7, wueVar);
                b82.o0(getContext(), str, new yjf() {
                    @Override
                    public final void a(Object obj) {
                        tp6 a;
                        String str2 = (String) obj;
                        om9 om9Var = om9.this;
                        om9Var.getClass();
                        if (TextUtils.isEmpty(str2) || (a = tp6.a(str2, u0, M)) == null) {
                            return;
                        }
                        dl9 dl9Var = om9Var.U3;
                        if (dl9Var != null) {
                            dl9Var.d();
                        }
                        cm9 cm9Var2 = om9Var.y3;
                        if (cm9Var2 != null) {
                            cm9Var2.e(false);
                        }
                        gk9 gk9Var2 = gk9Var;
                        gk9Var2.setLocked(false);
                        SpannableString spannableString = new SpannableString(" ");
                        spannableString.setSpan(a, 0, 1, 33);
                        Editable text2 = gk9Var2.getText();
                        int max = Math.max(0, Math.min(y, text2.length()));
                        text2.replace(max, Math.max(max, Math.min(w, text2.length())), spannableString);
                        runnable.run();
                        dl9 dl9Var2 = om9Var.U3;
                        if (dl9Var2 != null) {
                            dl9Var2.h();
                        }
                        om9Var.s3.onContentChanged();
                        int min = Math.min(max + 1, gk9Var2.length());
                        gk9Var2.P();
                        om9Var.post(new rl9(gk9Var2, min, (byte) 3));
                    }
                }, wueVar);
            }
        }
    }

    public final void k5(float f, float f2) {
        kmc o;
        tp9 tp9Var = this.t4;
        if (this.M3 && tp9Var != null && this.I3 == tp9Var && (o = tp9Var.o((int) ((f - tp9Var.getLeft()) - getLeft()), (int) ((f2 - tp9Var.getTop()) - getTop()))) != null && o != this.P3) {
            this.P3 = o;
            tp9Var.y(this.O3, o);
        }
    }

    public final fm9 l2() {
        int i;
        int i2;
        cm9 cm9Var = this.y3;
        if (cm9Var != null && cm9Var.w() && !L3()) {
            hm0 J4 = J4(cm9Var.p0);
            ArrayList arrayList = this.w3;
            int indexOf = arrayList.indexOf(J4);
            int indexOf2 = arrayList.indexOf(J4(cm9Var.s0));
            if (indexOf >= 0 && indexOf2 >= 0) {
                if (indexOf > indexOf2) {
                    i2 = indexOf;
                    i = indexOf2;
                } else {
                    i = indexOf;
                    i2 = indexOf2;
                }
                for (int i3 = i; i3 <= i2; i3++) {
                    hm0 hm0Var = (hm0) arrayList.get(i3);
                    if (hm0Var.i || C3(hm0Var)) {
                        return null;
                    }
                }
                return new fm9(this, i, i2, cm9Var.r0, cm9Var.u0);
            }
            return null;
        }
        return null;
    }

    public final void l4() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.om9.l4():void");
    }

    public final void l5() {
        cq9 cq9Var;
        hm0 hm0Var;
        yl9 yl9Var;
        ac9 itemAnimator = getItemAnimator();
        setItemAnimator(null);
        this.j3.O(true);
        for (int i = 0; i < getChildCount(); i++) {
            View childAt = getChildAt(i);
            if ((childAt instanceof cq9) && (hm0Var = (cq9Var = (cq9) childAt).y) != null && (yl9Var = cq9Var.H) != null) {
                cq9Var.d(hm0Var, yl9Var, cq9Var.I);
            }
        }
        post(new ll9(this, itemAnimator, (byte) 0));
    }

    public final int m2(int i) {
        gk9 N2 = N2(i);
        if (N2 != null) {
            return N2.length();
        }
        cq9 z2 = z2(i);
        if (z2 != null) {
            return z2.getEditText().length();
        }
        hm0 J4 = J4(i);
        if (J4 == null) {
            return 0;
        }
        return cq9.y(J4.b).length();
    }

    public final boolean m3(android.view.KeyEvent r25) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.om9.m3(android.view.KeyEvent):boolean");
    }

    public final void m4(int i) {
        View L4 = L4(i);
        if (L4 instanceof qj9) {
            ((qj9) L4).b();
        }
    }

    public final void m5(hm0 hm0Var, String str) {
        hm0 hm0Var2;
        if (hm0Var != null) {
            wjc wjcVar = hm0Var.b;
            if (wjcVar instanceof llc) {
                llc llcVar = (llc) wjcVar;
                if (!TextUtils.equals(llcVar.language, str)) {
                    dl9 dl9Var = this.U3;
                    if (dl9Var != null) {
                        dl9Var.d();
                    }
                    llcVar.language = str;
                    cq9 z2 = z2(this.w3.indexOf(hm0Var));
                    if (z2 != null && (hm0Var2 = z2.y) != null) {
                        z2.J(hm0Var2.b, true);
                        z2.L = null;
                        z2.B();
                    }
                    dl9 dl9Var2 = this.U3;
                    if (dl9Var2 != null) {
                        dl9Var2.h();
                    }
                }
            }
        }
    }

    public final trc n2() {
        if (p3()) {
            ArrayList<wjc> e3 = e3();
            if (e3.isEmpty()) {
                return null;
            }
            trc trcVar = new trc();
            trcVar.blocks = e3;
            trcVar.photos = G2();
            trcVar.documents = D2();
            return trcVar;
        }
        return null;
    }

    public final boolean n3(android.view.MotionEvent r15) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.om9.n3(android.view.MotionEvent):boolean");
    }

    public final void n4(int i) {
        hm0 J4 = J4(i);
        gk9 N2 = N2(i);
        if (C3(J4) && N2 != null) {
            ((mkc) J4.b).title = eq9.f(N2.getText());
        }
    }

    public final wjc o2(int i, int i2, int i3, int i4, boolean z, int[] iArr) {
        dlc dlcVar;
        glc glcVar;
        int i5;
        urc urcVar;
        int i6;
        hm0 hm0Var;
        urc urcVar2;
        ArrayList arrayList;
        boolean z2;
        boolean z3;
        int i7 = i3;
        int i8 = i4;
        if (z) {
            glcVar = new glc();
            dlcVar = null;
        } else {
            dlcVar = new dlc();
            glcVar = null;
        }
        int i9 = i;
        int i10 = 1;
        while (i9 < i7) {
            om9 om9Var = this;
            ArrayList arrayList2 = om9Var.w3;
            hm0 hm0Var2 = (hm0) arrayList2.get(i9);
            if (hm0Var2.k.size() > i8 || (i5 = hm0Var2.c) < i2) {
                break;
            }
            if (i5 == i2) {
                if (hm0Var2.d > 0) {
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
            boolean J3 = J3(hm0Var2.b);
            if (!J3) {
                wjc wjcVar = hm0Var2.b;
                if (wjcVar == null) {
                    urcVar = null;
                } else {
                    urcVar = wjcVar.text;
                }
                if (urcVar == null) {
                    urcVar = new urc();
                }
            } else {
                urcVar = null;
            }
            int i11 = i9 + 1;
            ArrayList arrayList3 = new ArrayList();
            if (J3) {
                O2(hm0Var2, arrayList3);
            }
            while (i11 < i7) {
                hm0 hm0Var3 = (hm0) arrayList2.get(i11);
                if (hm0Var3.k.size() > i8) {
                    break;
                }
                hm0Var = hm0Var2;
                int i12 = hm0Var3.c;
                if (i12 >= i2) {
                    if (i12 == i2) {
                        if (J3(hm0Var3.b)) {
                            O2(hm0Var3, arrayList3);
                            i11++;
                            hm0Var2 = hm0Var;
                        }
                    } else {
                        if (hm0Var3.d > 0) {
                            urcVar2 = urcVar;
                            z2 = true;
                        } else {
                            urcVar2 = urcVar;
                            z2 = false;
                        }
                        ArrayList arrayList4 = arrayList3;
                        int[] iArr2 = {i11};
                        om9 om9Var2 = om9Var;
                        i6 = i11;
                        arrayList = arrayList4;
                        wjc o2 = om9Var2.o2(i6, i12, i7, i8, z2, iArr2);
                        if (o2 != null) {
                            arrayList.add(o2);
                        }
                        i11 = iArr2[0];
                        if (i11 <= i6) {
                            break;
                        }
                        om9Var = this;
                        i7 = i3;
                        i8 = i4;
                        urcVar = urcVar2;
                        hm0Var2 = hm0Var;
                        arrayList3 = arrayList;
                    }
                }
                i6 = i11;
                break;
            }
            i6 = i11;
            hm0Var = hm0Var2;
            urcVar2 = urcVar;
            arrayList = arrayList3;
            if (!J3 && arrayList.isEmpty()) {
                if (z) {
                    ?? tLObject = new TLObject();
                    tLObject.num = vp1.o(i10, ".");
                    tLObject.text = urcVar2;
                    tLObject.checkbox = hm0Var.e;
                    tLObject.checked = hm0Var.f;
                    glcVar.items.add(tLObject);
                } else {
                    ?? tLObject2 = new TLObject();
                    tLObject2.text = urcVar2;
                    tLObject2.checkbox = hm0Var.e;
                    tLObject2.checked = hm0Var.f;
                    dlcVar.items.add(tLObject2);
                }
            } else {
                ArrayList<wjc> arrayList5 = new ArrayList<>();
                if (!J3) {
                    ?? tLObject3 = new TLObject();
                    tLObject3.text = urcVar2;
                    arrayList5.add(tLObject3);
                }
                arrayList5.addAll(arrayList);
                if (!arrayList5.isEmpty()) {
                    if (z) {
                        fmc fmcVar = new fmc();
                        fmcVar.num = vp1.o(i10, ".");
                        fmcVar.blocks = arrayList5;
                        fmcVar.checkbox = hm0Var.e;
                        fmcVar.checked = hm0Var.f;
                        glcVar.items.add(fmcVar);
                    } else {
                        amc amcVar = new amc();
                        amcVar.blocks = arrayList5;
                        amcVar.checkbox = hm0Var.e;
                        amcVar.checked = hm0Var.f;
                        dlcVar.items.add(amcVar);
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
            if (!glcVar.items.isEmpty()) {
                return glcVar;
            }
        } else if (!dlcVar.items.isEmpty()) {
            return dlcVar;
        }
        return null;
    }

    public final boolean o3(defpackage.tp9 r9, int r10, int r11) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.om9.o3(tp9, int, int):boolean");
    }

    public final void o4(int i) {
        View L4 = L4(i);
        if (L4 instanceof cq9) {
            ((cq9) L4).v();
        }
    }

    public final void o5(java.lang.CharSequence r19) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.om9.o5(java.lang.CharSequence):void");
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
                int M = (pm.M(8.0f) + I.getBottom()) - (i5 - getPaddingBottom());
                if (M > 0) {
                    post(new fl9(this, M, (byte) 3));
                }
            }
        }
        this.V3 = i5;
    }

    public final boolean p2() {
        gk9 editText;
        int length;
        int y;
        int w;
        Editable text;
        cn9[] cn9VarArr;
        cm9 cm9Var = this.y3;
        if (cm9Var != null && cm9Var.w() && cm9Var.p0 == cm9Var.s0) {
            if (Q3()) {
                int i = cm9Var.p0;
                int i2 = cm9Var.q0;
                if (i2 == cm9Var.t0) {
                    editText = Z4(i, i2);
                    if (editText != null && (y = dd8.y(cm9Var.r0, cm9Var.u0, (length = editText.length()), 0)) < (w = dd8.w(cm9Var.r0, cm9Var.u0, length, 0))) {
                        text = editText.getText();
                        if (text == null && y < w) {
                            for (cn9 cn9Var : (cn9[]) text.getSpans(y, w, cn9.class)) {
                                if (text.getSpanStart(cn9Var) >= w || text.getSpanEnd(cn9Var) <= y) {
                                }
                            }
                            return true;
                        }
                    }
                }
            } else {
                if (D3()) {
                    editText = N2(cm9Var.p0);
                } else if (B3()) {
                    editText = x2(cm9Var.p0);
                } else if (L3()) {
                    editText = t4(cm9Var.p0);
                } else {
                    cq9 R4 = R4();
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
        throw new UnsupportedOperationException("Method not decompiled: defpackage.om9.p3():boolean");
    }

    public final void p4(int i, int i2) {
        wp9 m;
        View L4 = L4(i);
        if (L4 instanceof tp9) {
            tp9 tp9Var = (tp9) L4;
            if (i2 == 0) {
                tp9Var.w();
                return;
            }
            kmc h = tp9Var.h(i2);
            if (h != null && (m = tp9Var.getGrid().m(h)) != null) {
                gqe.d(h, m.a.getText());
            }
        }
    }

    public final boolean q2() {
        int[] O4 = O4();
        if (O4 == null) {
            return r2(I2());
        }
        for (int i = O4[0]; i <= O4[1]; i++) {
            if (r2((hm0) this.w3.get(i))) {
                return true;
            }
        }
        return false;
    }

    public final boolean r2(hm0 hm0Var) {
        ArrayList arrayList;
        int indexOf;
        if (hm0Var != null && (indexOf = (arrayList = this.w3).indexOf(hm0Var)) >= 0 && indexOf >= 0 && indexOf < arrayList.size()) {
            hm0 hm0Var2 = (hm0) arrayList.get(indexOf);
            if (hm0Var2.c == 0) {
                wjc wjcVar = hm0Var2.b;
                if (!(wjcVar instanceof ilc) && !H3(wjcVar) && !(wjcVar instanceof llc) && !(wjcVar instanceof tkc) && !s2(indexOf)) {
                    return false;
                }
            } else if (indexOf <= 0 || ((hm0) arrayList.get(indexOf - 1)).c < hm0Var2.c) {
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
            for (f47 f47Var : W3((hm0) arrayList.get(i))) {
                if (f47Var.a()) {
                    return true;
                }
            }
            i++;
        }
    }

    public final void r4(gk9 gk9Var) {
        if (gk9Var == null) {
            return;
        }
        gk9Var.g2 = this.u3;
        gk9Var.setInlineButtonContext(this.q3);
        gk9Var.setInlineButtonClickListener(new pl9(this));
    }

    public final boolean s2(int i) {
        if (i > 0) {
            ArrayList arrayList = this.w3;
            if (i < arrayList.size() && J3(((hm0) arrayList.get(i)).b) && ((hm0) arrayList.get(i - 1)).c >= 1) {
                return true;
            }
            return false;
        }
        return false;
    }

    public final void s3() {
        for (int i = 0; i < getChildCount(); i++) {
            View childAt = getChildAt(i);
            if (childAt instanceof cq9) {
                cq9 cq9Var = (cq9) childAt;
                cq9Var.f.m();
                cq9Var.h.m();
            } else if (childAt instanceof tp9) {
                tp9 tp9Var = (tp9) childAt;
                vp9 vp9Var = tp9Var.w;
                tp9Var.r.m();
                for (int i2 = 0; i2 < vp9Var.getChildCount(); i2++) {
                    View childAt2 = vp9Var.getChildAt(i2);
                    if (childAt2 instanceof wp9) {
                        ((wp9) childAt2).a.m();
                    }
                }
            } else if (childAt instanceof qj9) {
                ((qj9) childAt).getCaptionEditText().m();
            } else if (childAt instanceof vj9) {
                ((vj9) childAt).getEditText().m();
            }
        }
    }

    public final int s4(int i) {
        Layout layout;
        View L4 = L4(i);
        if (!(L4 instanceof cq9) || (layout = ((cq9) L4).getEditText().getLayout()) == null) {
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

    public void setFileRefParentObject(z77 z77Var) {
        this.t3 = z77Var;
    }

    public void setInitialText(CharSequence charSequence) {
        if (charSequence == null) {
            return;
        }
        this.Y3 = new ArrayList();
        ArrayList arrayList = this.w3;
        b3(arrayList, tn9.b(charSequence), this.x3);
        for (int size = arrayList.size(); size < arrayList.size(); size++) {
            this.Y3.add((hm0) arrayList.get(size));
        }
        this.j3.O(false);
    }

    public final boolean t2() {
        int[] O4 = O4();
        if (O4 == null) {
            return u2(I2());
        }
        for (int i = O4[0]; i <= O4[1]; i++) {
            if (u2((hm0) this.w3.get(i))) {
                return true;
            }
        }
        return false;
    }

    public final void t3(boolean z) {
        cm9 cm9Var = this.y3;
        if (cm9Var != null) {
            if (z) {
                cm9Var.e(false);
            } else {
                pm.r(cm9Var.m0);
                cm9Var.t();
            }
        }
        if (z) {
            a3();
        } else {
            s3();
        }
    }

    public final gk9 t4(int i) {
        View L4 = L4(i);
        if (L4 instanceof cq9) {
            return ((cq9) L4).getAuthorEditText();
        }
        return null;
    }

    public final boolean u2(hm0 hm0Var) {
        ArrayList arrayList;
        int indexOf;
        if (hm0Var == null || (indexOf = (arrayList = this.w3).indexOf(hm0Var)) < 0 || hm0Var.c <= 0 || indexOf < 0 || indexOf >= arrayList.size() || ((hm0) arrayList.get(indexOf)).c <= 0) {
            return false;
        }
        return true;
    }

    public final boolean u3(int i) {
        if (((hm0) this.w3.get(i)).c + 1 <= gg7.w1(this.q3).r4.p0.f() - 6) {
            return true;
        }
        return false;
    }

    public final boolean v2() {
        dl9 dl9Var = this.U3;
        if (dl9Var != null) {
            if (dl9Var.e || !dl9Var.b.isEmpty()) {
                return true;
            }
            return false;
        }
        return false;
    }

    public final boolean v3(int i, boolean z, boolean z2) {
        boolean z3;
        hm0 hm0Var;
        int i2;
        int i3 = 0;
        if (i >= 0) {
            ArrayList arrayList = this.w3;
            if (i < arrayList.size()) {
                hm0 hm0Var2 = (hm0) arrayList.get(i);
                if (z) {
                    if (hm0Var2.c > 0) {
                        y2(i);
                        return true;
                    }
                } else if (hm0Var2.c == 0) {
                    wjc wjcVar = hm0Var2.b;
                    if (!(wjcVar instanceof ilc) && !H3(wjcVar) && !(wjcVar instanceof llc) && !(wjcVar instanceof tkc)) {
                        z3 = false;
                    } else {
                        z3 = true;
                    }
                    if ((z3 || s2(i)) && u3(i)) {
                        if (i > 0) {
                            hm0Var = (hm0) arrayList.get(i - 1);
                        } else {
                            hm0Var = null;
                        }
                        if (z3) {
                            hm0Var2.c = 1;
                            if (hm0Var != null && hm0Var.d > 0) {
                                i3 = 1;
                            }
                            hm0Var2.d = i3;
                            return true;
                        }
                        hm0Var2.c = hm0Var.c;
                        if (hm0Var.d > 0) {
                            i2 = 1;
                        } else {
                            i2 = 0;
                        }
                        hm0Var2.d = i2;
                        hm0Var2.e = false;
                        hm0Var2.f = false;
                        return true;
                    }
                } else if ((z2 || (i != 0 && ((hm0) arrayList.get(i - 1)).c >= hm0Var2.c)) && u3(i)) {
                    hm0Var2.c++;
                    return true;
                }
            }
        }
        return false;
    }

    public final void w2(hm0 hm0Var, f47 f47Var) {
        mm9 mm9Var = this.s3;
        IdentityHashMap identityHashMap = this.l4;
        IdentityHashMap identityHashMap2 = this.k4;
        if (f47Var == null) {
            for (f47 f47Var2 : W3(hm0Var)) {
                rn9 rn9Var = (rn9) identityHashMap2.remove(f47Var2);
                if (rn9Var != null) {
                    rn9Var.b();
                }
                nn9 nn9Var = (nn9) identityHashMap.remove(f47Var2);
                if (nn9Var != null) {
                    nn9Var.a();
                }
            }
            ArrayList arrayList = this.w3;
            int indexOf = arrayList.indexOf(hm0Var);
            if (indexOf >= 0) {
                dl9 dl9Var = this.U3;
                if (dl9Var != null) {
                    dl9Var.d();
                }
                arrayList.remove(indexOf);
                this.j3.O(true);
                dl9 dl9Var2 = this.U3;
                if (dl9Var2 != null) {
                    dl9Var2.h();
                }
            }
            mm9Var.onContentChanged();
            return;
        }
        rn9 rn9Var2 = (rn9) identityHashMap2.remove(f47Var);
        if (rn9Var2 != null) {
            rn9Var2.b();
        }
        nn9 nn9Var2 = (nn9) identityHashMap.remove(f47Var);
        if (nn9Var2 != null) {
            nn9Var2.a();
        }
        dl9 dl9Var3 = this.U3;
        if (dl9Var3 != null) {
            dl9Var3.d();
        }
        A4(hm0Var, f47Var);
        dl9 dl9Var4 = this.U3;
        if (dl9Var4 != null) {
            dl9Var4.h();
        }
        mm9Var.onContentChanged();
    }

    public final void w3(boolean z) {
        hm0 I2;
        int[] O4 = O4();
        if (O4 != null) {
            int i = O4[0];
            int i2 = O4[1];
            if (i == i2) {
                I2 = (hm0) this.w3.get(i);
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
                dl9 dl9Var = this.U3;
                if (dl9Var != null) {
                    dl9Var.d();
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
                    hm0 hm0Var = (hm0) arrayList.get(i);
                    if (hm0Var.c >= 1 && (i == 0 || ((hm0) arrayList.get(i - 1)).c < hm0Var.c)) {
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
                    if (findFocus() instanceof gk9) {
                        c2();
                    } else {
                        this.j3.O(false);
                    }
                    dl9 dl9Var2 = this.U3;
                    if (dl9Var2 != null) {
                        dl9Var2.h();
                    }
                }
                return z2;
            }
        }
        return false;
    }

    public final gk9 x2(int i) {
        View L4 = L4(i);
        if (L4 instanceof qj9) {
            return ((qj9) L4).getCaptionEditText();
        }
        return null;
    }

    public final void x3(hm0 hm0Var, ArrayList arrayList, HashMap hashMap, ArrayList arrayList2) {
        ArrayList arrayList3 = hm0Var.k;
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
                hm0 hm0Var2 = new hm0(new TLObject(), 0, 0);
                hm0Var2.t = longValue;
                for (int i3 = 0; i3 <= i2; i3++) {
                    hm0Var2.k.add((Long) arrayList3.get(i3));
                }
                int i4 = mp9.b;
                aff M = aff.M(mp9.class);
                M.H = hm0Var2;
                M.I = this.q4;
                arrayList2.add(M);
                this.A4.add(hm0Var2);
            }
        }
    }

    public final void x4(hm0 hm0Var) {
        View L1 = L1(hm0Var);
        if (L1 instanceof ln9) {
            ln9 ln9Var = (ln9) L1;
            ArrayList arrayList = ln9Var.H;
            if (ln9Var.a != null) {
                ln9Var.p();
                if (ln9Var.d0 >= arrayList.size()) {
                    ln9Var.d0 = Math.max(0, arrayList.size() - 1);
                }
                ln9Var.q(false);
                ln9Var.requestLayout();
                ln9Var.invalidate();
            }
        }
    }

    public final void y2(int i) {
        hm0 hm0Var;
        int i2;
        ArrayList arrayList = this.w3;
        hm0 hm0Var2 = (hm0) arrayList.get(i);
        int i3 = hm0Var2.c;
        if (i3 > 0) {
            int i4 = i3 - 1;
            hm0Var2.c = i4;
            if (i4 == 0) {
                hm0Var2.d = 0;
                hm0Var2.e = false;
                hm0Var2.f = false;
            }
            while (true) {
                i++;
                if (i < arrayList.size() && (i2 = (hm0Var = (hm0) arrayList.get(i)).c) > i3) {
                    hm0Var.c = i2 - 1;
                } else {
                    return;
                }
            }
        }
    }

    public final void y3() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.om9.y3():void");
    }

    public final void y4() {
        post(new v72(this, (byte) 3));
    }

    public final cq9 z2(int i) {
        if (i < 0) {
            return null;
        }
        View m = this.i3.m(i);
        if (!(m instanceof cq9)) {
            return null;
        }
        return (cq9) m;
    }

    public final void z3(defpackage.hm0 r12) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.om9.z3(hm0):void");
    }

    public final void z4(int i) {
        ArrayList arrayList = this.w3;
        int min = Math.min(arrayList.size() - 1, i + 1);
        for (int max = Math.max(0, i - 1); max <= min; max++) {
            hm0 hm0Var = (hm0) arrayList.get(max);
            if (hm0Var.c > 0) {
                View L1 = L1(hm0Var);
                if (L1 instanceof cq9) {
                    ((cq9) L1).F();
                }
            }
        }
    }
}
