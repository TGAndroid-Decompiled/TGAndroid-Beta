package defpackage;

import android.app.Activity;
import android.graphics.Color;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import java.util.ArrayList;
import java.util.HashMap;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.h;
import org.telegram.ui.l;
public final class iy extends qb9 {
    public tcd I;
    public ikc J;
    public boolean K;
    public int L;
    public final boolean M;
    public int[] N;
    public int O;
    public final l Q;
    public final Activity c;
    public final ArrayList d = new ArrayList();
    public final ArrayList e = new ArrayList();
    public final ArrayList f = new ArrayList();
    public final HashMap h = new HashMap();
    public final HashMap n = new HashMap();
    public final HashMap r = new HashMap();
    public final HashMap s = new HashMap();
    public final ArrayList w = new ArrayList();
    public final HashMap x = new HashMap();
    public final ArrayList y = new ArrayList();
    public final HashMap H = new HashMap();
    public final b1 P = new b1(this, (byte) 28);

    public iy(l lVar, Activity activity, boolean z) {
        this.Q = lVar;
        this.c = activity;
        this.M = z;
    }

    public static int I(wjc wjcVar) {
        if (wjcVar instanceof ilc) {
            return 0;
        }
        if (!(wjcVar instanceof vkc) && !l.H(wjcVar)) {
            if (wjcVar instanceof nkc) {
                return 2;
            }
            if (wjcVar instanceof pkc) {
                return 3;
            }
            if (wjcVar instanceof rlc) {
                return 4;
            }
            if (wjcVar instanceof wlc) {
                return 5;
            }
            if (wjcVar instanceof mlc) {
                return 6;
            }
            if (wjcVar instanceof dkc) {
                return 7;
            }
            if (wjcVar instanceof olc) {
                return 8;
            }
            if (wjcVar instanceof jlc) {
                return 9;
            }
            if (wjcVar instanceof bkc) {
                return 10;
            }
            if (wjcVar instanceof ulc) {
                return 11;
            }
            if (wjcVar instanceof zx) {
                return 12;
            }
            if (wjcVar instanceof tkc) {
                return 13;
            }
            if (wjcVar instanceof llc) {
                return 14;
            }
            if (wjcVar instanceof qlc) {
                return 15;
            }
            if (wjcVar instanceof qkc) {
                return 16;
            }
            if (wjcVar instanceof jkc) {
                return 17;
            }
            if (wjcVar instanceof ikc) {
                return 18;
            }
            if (wjcVar instanceof zjc) {
                return 19;
            }
            if (wjcVar instanceof clc) {
                return 20;
            }
            if (wjcVar instanceof cy) {
                return 21;
            }
            if (wjcVar instanceof elc) {
                return 22;
            }
            if (wjcVar instanceof ey) {
                return 23;
            }
            if (wjcVar instanceof mkc) {
                return 24;
            }
            if (wjcVar instanceof slc) {
                return 25;
            }
            if (wjcVar instanceof nlc) {
                return 26;
            }
            if (wjcVar instanceof fy) {
                return 28;
            }
            if (wjcVar instanceof flc) {
                return 92;
            }
            if (wjcVar instanceof xx) {
                return I(((xx) wjcVar).b);
            }
            if (wjcVar instanceof lkc) {
                return I(((lkc) wjcVar).cover);
            }
            return 100;
        }
        return 1;
    }

    @Override
    public final boolean D(rc9 rc9Var) {
        int i = rc9Var.f;
        if (i != 23 && i != 24) {
            return false;
        }
        return true;
    }

    public final void E(iy iyVar, wjc wjcVar) {
        boolean z = wjcVar instanceof jlc;
        ArrayList arrayList = this.f;
        int i = 0;
        if (z) {
            jlc jlcVar = (jlc) wjcVar;
            TLRPC.Photo f = hy.f(this.I, jlcVar.photo_id);
            if (f != null) {
                jlcVar.thumb = le4.y(f.sizes, 56, true, null, false);
                jlcVar.thumbObject = f;
                arrayList.add(wjcVar);
            }
        } else if ((wjcVar instanceof wlc) && hy.g(iyVar.I, wjcVar)) {
            wlc wlcVar = (wlc) wjcVar;
            TLRPC.Document b = hy.b(this.I, wlcVar.video_id);
            if (b != null) {
                wlcVar.thumb = le4.y(b.thumbs, 56, true, null, false);
                wlcVar.thumbObject = b;
                arrayList.add(wjcVar);
            }
        } else {
            boolean z2 = wjcVar instanceof olc;
            l lVar = this.Q;
            if (z2) {
                olc olcVar = (olc) wjcVar;
                int size = olcVar.items.size();
                while (i < size) {
                    wjc wjcVar2 = olcVar.items.get(i);
                    wjcVar2.groupId = lVar.c0;
                    E(iyVar, wjcVar2);
                    i++;
                }
                lVar.c0++;
            } else if (wjcVar instanceof jkc) {
                jkc jkcVar = (jkc) wjcVar;
                int size2 = jkcVar.items.size();
                while (i < size2) {
                    wjc wjcVar3 = jkcVar.items.get(i);
                    wjcVar3.groupId = lVar.c0;
                    E(iyVar, wjcVar3);
                    i++;
                }
                lVar.c0++;
            } else if (wjcVar instanceof lkc) {
                E(iyVar, ((lkc) wjcVar).cover);
            }
        }
    }

    public final void F(defpackage.iy r24, defpackage.wjc r25, int r26, int r27, int r28) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.iy.F(iy, wjc, int, int, int):void");
    }

    public final void G(Object obj, wjc wjcVar) {
        if (!(obj instanceof isc)) {
            HashMap hashMap = this.x;
            if (hashMap.containsKey(obj)) {
                return;
            }
            hashMap.put(obj, wjcVar);
            this.y.add(obj);
        }
    }

    public final void H(int r28, defpackage.rc9 r29, defpackage.wjc r30, int r31, int r32, boolean r33) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.iy.H(int, rc9, wjc, int, int, boolean):void");
    }

    public final boolean J(xx xxVar) {
        wjc w = l.w(xxVar.a);
        if (w instanceof mkc) {
            return ((mkc) w).open;
        }
        if (w instanceof xx) {
            xx xxVar2 = (xx) w;
            wjc w2 = l.w(xxVar2.b);
            if (!(w2 instanceof mkc) || ((mkc) w2).open) {
                return J(xxVar2);
            }
            return false;
        }
        return false;
    }

    public final void K(wjc wjcVar) {
        if (wjcVar instanceof qkc) {
            wjc wjcVar2 = (qkc) wjcVar;
            L(null, wjcVar2.caption.text);
            L(null, wjcVar2.caption.credit);
            G(wjcVar2.caption.text, wjcVar2);
            G(wjcVar2.caption.credit, wjcVar2);
        } else if (wjcVar instanceof ilc) {
            wjc wjcVar3 = (ilc) wjcVar;
            L(null, wjcVar3.text);
            G(wjcVar3.text, wjcVar3);
        } else if (wjcVar instanceof clc) {
            wjc wjcVar4 = (clc) wjcVar;
            L(null, wjcVar4.text);
            G(wjcVar4.text, wjcVar4);
        } else if (wjcVar instanceof tkc) {
            wjc wjcVar5 = (tkc) wjcVar;
            L(null, wjcVar5.text);
            G(wjcVar5.text, wjcVar5);
        } else if (wjcVar instanceof vkc) {
            wjc wjcVar6 = (vkc) wjcVar;
            L(null, wjcVar6.text);
            G(wjcVar6.text, wjcVar6);
        } else if (l.H(wjcVar)) {
            urc urcVar = wjcVar.text;
            L(null, urcVar);
            G(urcVar, wjcVar);
        } else if (wjcVar instanceof llc) {
            wjc wjcVar7 = (llc) wjcVar;
            L(null, wjcVar7.text);
            G(wjcVar7.text, wjcVar7);
        } else if (wjcVar instanceof qlc) {
            wjc wjcVar8 = (qlc) wjcVar;
            L(null, wjcVar8.text);
            G(wjcVar8.text, wjcVar8);
        } else {
            int i = 0;
            if (wjcVar instanceof olc) {
                olc olcVar = (olc) wjcVar;
                L(null, olcVar.caption.text);
                L(null, olcVar.caption.credit);
                G(olcVar.caption.text, olcVar);
                G(olcVar.caption.credit, olcVar);
                int size = olcVar.items.size();
                while (i < size) {
                    K(olcVar.items.get(i));
                    i++;
                }
            } else if (wjcVar instanceof jlc) {
                wjc wjcVar9 = (jlc) wjcVar;
                L(null, wjcVar9.caption.text);
                L(null, wjcVar9.caption.credit);
                G(wjcVar9.caption.text, wjcVar9);
                G(wjcVar9.caption.credit, wjcVar9);
            } else if (wjcVar instanceof zx) {
                zx zxVar = (zx) wjcVar;
                urc urcVar2 = zxVar.e;
                if (urcVar2 != null) {
                    L(null, urcVar2);
                    G(zxVar.e, zxVar);
                    return;
                }
                wjc wjcVar10 = zxVar.d;
                if (wjcVar10 != null) {
                    K(wjcVar10);
                }
            } else if (wjcVar instanceof cy) {
                cy cyVar = (cy) wjcVar;
                urc urcVar3 = cyVar.e;
                if (urcVar3 != null) {
                    L(null, urcVar3);
                    G(cyVar.e, cyVar);
                    return;
                }
                wjc wjcVar11 = cyVar.d;
                if (wjcVar11 != null) {
                    K(wjcVar11);
                }
            } else if (wjcVar instanceof jkc) {
                jkc jkcVar = (jkc) wjcVar;
                L(null, jkcVar.caption.text);
                L(null, jkcVar.caption.credit);
                G(jkcVar.caption.text, jkcVar);
                G(jkcVar.caption.credit, jkcVar);
                int size2 = jkcVar.items.size();
                while (i < size2) {
                    K(jkcVar.items.get(i));
                    i++;
                }
            } else if (wjcVar instanceof pkc) {
                wjc wjcVar12 = (pkc) wjcVar;
                L(null, wjcVar12.caption.text);
                L(null, wjcVar12.caption.credit);
                G(wjcVar12.caption.text, wjcVar12);
                G(wjcVar12.caption.credit, wjcVar12);
            } else if (wjcVar instanceof rlc) {
                wjc wjcVar13 = (rlc) wjcVar;
                L(null, wjcVar13.text);
                G(wjcVar13.text, wjcVar13);
            } else if (wjcVar instanceof dkc) {
                dkc dkcVar = (dkc) wjcVar;
                L(null, dkcVar.text);
                L(null, dkcVar.caption_text);
                G(dkcVar.text, dkcVar);
                G(dkcVar.caption_text, dkcVar);
            } else if (wjcVar instanceof mkc) {
                mkc mkcVar = (mkc) wjcVar;
                L(null, mkcVar.title);
                G(mkcVar.title, mkcVar);
                int size3 = mkcVar.blocks.size();
                while (i < size3) {
                    K(mkcVar.blocks.get(i));
                    i++;
                }
            } else if (wjcVar instanceof wlc) {
                wjc wjcVar14 = (wlc) wjcVar;
                L(null, wjcVar14.caption.text);
                L(null, wjcVar14.caption.credit);
                G(wjcVar14.caption.text, wjcVar14);
                G(wjcVar14.caption.credit, wjcVar14);
            } else if (wjcVar instanceof mlc) {
                mlc mlcVar = (mlc) wjcVar;
                L(null, mlcVar.text);
                L(null, mlcVar.caption_text);
                G(mlcVar.text, mlcVar);
                G(mlcVar.caption_text, mlcVar);
            } else if (wjcVar instanceof zjc) {
                wjc wjcVar15 = (zjc) wjcVar;
                L(null, wjcVar15.caption.text);
                L(null, wjcVar15.caption.credit);
                G(wjcVar15.caption.text, wjcVar15);
                G(wjcVar15.caption.credit, wjcVar15);
            } else if (wjcVar instanceof slc) {
                slc slcVar = (slc) wjcVar;
                L(null, slcVar.title);
                G(slcVar.title, slcVar);
                int size4 = slcVar.rows.size();
                for (int i2 = 0; i2 < size4; i2++) {
                    lmc lmcVar = slcVar.rows.get(i2);
                    int size5 = lmcVar.cells.size();
                    for (int i3 = 0; i3 < size5; i3++) {
                        kmc kmcVar = lmcVar.cells.get(i3);
                        L(null, kmcVar.text);
                        G(kmcVar.text, slcVar);
                    }
                }
            } else if (wjcVar instanceof ulc) {
                wjc wjcVar16 = (ulc) wjcVar;
                L(null, wjcVar16.text);
                G(wjcVar16.text, wjcVar16);
            } else if (wjcVar instanceof lkc) {
                K(((lkc) wjcVar).cover);
            } else if (wjcVar instanceof bkc) {
                bkc bkcVar = (bkc) wjcVar;
                L(null, bkcVar.author);
                G(bkcVar.author, bkcVar);
            } else if (wjcVar instanceof elc) {
                wjc wjcVar17 = (elc) wjcVar;
                L(null, wjcVar17.caption.text);
                L(null, wjcVar17.caption.credit);
                G(wjcVar17.caption.text, wjcVar17);
                G(wjcVar17.caption.credit, wjcVar17);
            } else if (wjcVar instanceof nlc) {
                nlc nlcVar = (nlc) wjcVar;
                L(null, nlcVar.title);
                G(nlcVar.title, nlcVar);
            }
        }
    }

    public final void L(urc urcVar, urc urcVar2) {
        if (urcVar2 != null) {
            urcVar2.parentRichText = urcVar;
            if (urcVar2 instanceof jsc) {
                L(urcVar2, ((jsc) urcVar2).text);
            } else if (urcVar2 instanceof msc) {
                L(urcVar2, ((msc) urcVar2).text);
            } else if (urcVar2 instanceof asc) {
                L(urcVar2, ((asc) urcVar2).text);
            } else if (urcVar2 instanceof ysc) {
                L(urcVar2, ((ysc) urcVar2).text);
            } else if (urcVar2 instanceof usc) {
                L(urcVar2, ((usc) urcVar2).text);
            } else if (urcVar2 instanceof hsc) {
                L(urcVar2, ((hsc) urcVar2).text);
            } else if (urcVar2 instanceof rsc) {
                L(urcVar2, ((rsc) urcVar2).text);
            } else if (urcVar2 instanceof zsc) {
                L(urcVar2, ((zsc) urcVar2).text);
            } else if (urcVar2 instanceof dsc) {
                int size = urcVar2.texts.size();
                for (int i = 0; i < size; i++) {
                    L(urcVar2, urcVar2.texts.get(i));
                }
            } else if (urcVar2 instanceof vsc) {
                L(urcVar2, ((vsc) urcVar2).text);
            } else if (urcVar2 instanceof wsc) {
                L(urcVar2, ((wsc) urcVar2).text);
            } else if (urcVar2 instanceof nsc) {
                L(urcVar2, ((nsc) urcVar2).text);
            } else if (urcVar2 instanceof tsc) {
                L(urcVar2, ((tsc) urcVar2).text);
            } else if (urcVar2 instanceof vrc) {
                vrc vrcVar = (vrc) urcVar2;
                L(urcVar2, vrcVar.text);
                String lowerCase = vrcVar.name.toLowerCase();
                this.h.put(lowerCase, Integer.valueOf(this.e.size()));
                urc urcVar3 = vrcVar.text;
                boolean z = urcVar3 instanceof ssc;
                HashMap hashMap = this.r;
                if (z) {
                    if (!TextUtils.isEmpty(((ssc) urcVar3).text_plain)) {
                        hashMap.put(lowerCase, vrcVar);
                    }
                } else if (!(urcVar3 instanceof isc)) {
                    hashMap.put(lowerCase, vrcVar);
                }
                this.n.put(lowerCase, -1);
            }
        }
    }

    public final void M() {
        ArrayList arrayList = this.d;
        arrayList.clear();
        ArrayList arrayList2 = this.e;
        int size = arrayList2.size();
        for (int i = 0; i < size; i++) {
            wjc wjcVar = (wjc) arrayList2.get(i);
            wjc w = l.w(wjcVar);
            if (!(w instanceof xx) || J((xx) w)) {
                arrayList.add(wjcVar);
            }
        }
        if (arrayList.size() < 100) {
            Utilities.e.a(this.P);
            Utilities.e.c(this.P, 100L);
        }
    }

    @Override
    public final int b() {
        int i;
        tcd tcdVar = this.I;
        if (tcdVar != null && tcdVar.cached_page != null) {
            i = this.d.size();
            if (this.I.cached_page.local == null) {
                i++;
            }
        } else {
            i = 0;
        }
        if (this.M) {
            return i + 1;
        }
        return i;
    }

    @Override
    public final int d(int i) {
        vjc vjcVar;
        if (this.M) {
            if (i == 0) {
                return 2147483646;
            }
            i--;
        }
        ArrayList arrayList = this.d;
        if (i == arrayList.size()) {
            tcd tcdVar = this.I;
            if (tcdVar != null && (vjcVar = tcdVar.cached_page) != null && vjcVar.web) {
                return 91;
            }
            return 90;
        }
        return I((wjc) arrayList.get(i));
    }

    @Override
    public final void f() {
        M();
        super.f();
    }

    @Override
    public final void g(int i) {
        M();
        super.g(i);
    }

    @Override
    public final void j(int i, int i2) {
        M();
        super.j(i, i2);
    }

    @Override
    public final void m(int i, int i2) {
        M();
        super.m(i, i2);
    }

    @Override
    public final void n(int i, int i2, Object obj) {
        M();
        super.n(i, i2, obj);
    }

    @Override
    public final void p(int i, int i2) {
        M();
        super.p(i, i2);
    }

    @Override
    public final void q(int i, int i2) {
        M();
        super.q(i, i2);
    }

    @Override
    public final void t(rc9 rc9Var, int i) {
        if (this.M) {
            i--;
        }
        int i2 = i;
        if (i2 >= 0) {
            ArrayList arrayList = this.d;
            if (i2 < arrayList.size()) {
                H(rc9Var.f, rc9Var, (wjc) arrayList.get(i2), i2, arrayList.size(), false);
            }
        }
    }

    @Override
    public final rc9 x(ViewGroup viewGroup, int i) {
        TextView textView;
        View jwVar;
        View cxVar;
        Activity activity = this.c;
        if (i != 2147483646) {
            l lVar = this.Q;
            switch (i) {
                case 0:
                    jwVar = new jw(activity, lVar, this);
                    textView = jwVar;
                    break;
                case 1:
                    jwVar = new dw(activity, lVar, this);
                    textView = jwVar;
                    break;
                case 2:
                    textView = new xv(activity);
                    break;
                case 3:
                    jwVar = new h(lVar, activity, this);
                    textView = jwVar;
                    break;
                case 4:
                    jwVar = new xw(activity, lVar, this);
                    textView = jwVar;
                    break;
                case 5:
                    cxVar = new cx(activity, lVar, this, 0);
                    textView = cxVar;
                    break;
                case 6:
                    jwVar = new ow(activity, lVar, this);
                    textView = jwVar;
                    break;
                case 7:
                    jwVar = new nv(activity, lVar, this);
                    textView = jwVar;
                    break;
                case 8:
                    jwVar = new vw(lVar, activity, this);
                    textView = jwVar;
                    break;
                case 9:
                    cxVar = new kw(activity, lVar, this, 0);
                    textView = cxVar;
                    break;
                case 10:
                    jwVar = new mv(activity, lVar, this);
                    textView = jwVar;
                    break;
                case 11:
                    jwVar = new ax(activity, lVar, this);
                    textView = jwVar;
                    break;
                case 12:
                    jwVar = new fw(activity, lVar, this);
                    textView = jwVar;
                    break;
                case 13:
                    jwVar = new cw(activity, lVar, this);
                    textView = jwVar;
                    break;
                case 14:
                    jwVar = new nw(activity, lVar, this);
                    textView = jwVar;
                    break;
                case 15:
                    jwVar = new ww(activity, lVar, this);
                    textView = jwVar;
                    break;
                case 16:
                    jwVar = new bw(activity, lVar, this);
                    textView = jwVar;
                    break;
                case 17:
                    jwVar = new uv(lVar, activity, this);
                    textView = jwVar;
                    break;
                case 18:
                    cxVar = new ov(activity, lVar, this, 0);
                    textView = cxVar;
                    break;
                case 19:
                    jwVar = new lv(activity, lVar, this);
                    textView = jwVar;
                    break;
                case 20:
                    jwVar = new ew(activity, lVar, this);
                    textView = jwVar;
                    break;
                case 21:
                    jwVar = new iw(activity, lVar, this);
                    textView = jwVar;
                    break;
                case 22:
                    jwVar = new gw(activity, lVar, this);
                    textView = jwVar;
                    break;
                case 23:
                    jwVar = new pw(activity, lVar, this);
                    textView = jwVar;
                    break;
                case 24:
                    jwVar = new wv(activity, lVar, this);
                    textView = jwVar;
                    break;
                case 25:
                    jwVar = new zw(activity, lVar, this);
                    textView = jwVar;
                    break;
                case 26:
                    jwVar = new qw(activity, lVar, this);
                    textView = jwVar;
                    break;
                case 27:
                    View view = new View(activity);
                    view.setImportantForAccessibility(2);
                    textView = view;
                    break;
                case 28:
                    textView = new rw(activity, lVar);
                    break;
                default:
                    switch (i) {
                        case 90:
                            textView = new qx(lVar, activity, false);
                            break;
                        case 91:
                            textView = new qx(lVar, activity, true);
                            break;
                        case 92:
                            textView = new hw(activity, lVar);
                            break;
                        default:
                            TextView textView2 = new TextView(activity);
                            textView2.setBackgroundColor(-65536);
                            textView2.setTextColor(-16777216);
                            textView2.setTextSize(1, 20.0f);
                            textView = textView2;
                            break;
                    }
            }
        } else {
            View b72Var = new b72(activity, (byte) 2);
            b72Var.setImportantForAccessibility(2);
            textView = b72Var;
        }
        textView.setLayoutParams(new dc9(-1, -2));
        textView.setFocusable(true);
        return new rc9(textView);
    }

    @Override
    public final void y(rc9 rc9Var) {
        int i;
        int i2 = rc9Var.f;
        if (i2 != 90 && i2 != 91) {
            return;
        }
        qx qxVar = (qx) rc9Var.a;
        vjc vjcVar = this.I.cached_page;
        if (vjcVar != null) {
            i = vjcVar.views;
        } else {
            i = 0;
        }
        TextView textView = qxVar.b;
        TextView textView2 = qxVar.a;
        if (i == 0) {
            qxVar.c = false;
            textView.setVisibility(8);
            textView2.setGravity(17);
        } else {
            qxVar.c = true;
            textView.setVisibility(0);
            textView2.setGravity(21);
            textView.setText(rf6.H(',', "Views", i));
        }
        int i3 = ave.G6;
        int v0 = ave.v0(null, i3, false);
        int i4 = ave.s6;
        textView2.setTextColor(ave.v0(null, i4, false));
        textView.setTextColor(ave.v0(null, i4, false));
        textView2.setBackgroundColor(Color.argb(34, Color.red(v0), Color.green(v0), Color.blue(v0)));
        bwe.X(textView2, i4, null);
        bwe.X(textView, i4, null);
        bwe.i(textView2, bwe.g(i3, 34), null);
    }
}
