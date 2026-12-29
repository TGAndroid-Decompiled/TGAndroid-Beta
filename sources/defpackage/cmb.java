package defpackage;

import android.app.Dialog;
import android.content.Context;
import android.net.Uri;
import android.text.TextUtils;
import android.view.SurfaceView;
import android.view.WindowManager;
import j$.util.concurrent.ConcurrentHashMap;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
public final class cmb implements pg8 {
    public final pfb a;
    public final ArrayList b;
    public final Context c;
    public final lmb d;

    public cmb(lmb lmbVar, pfb pfbVar, ArrayList arrayList, Context context) {
        this.d = lmbVar;
        this.a = pfbVar;
        this.b = arrayList;
        this.c = context;
    }

    public final void a(int i, long j) {
        lmb lmbVar = this.d;
        if (lmbVar.N == i && lmbVar.M == j) {
            return;
        }
        lmbVar.M = j;
        lmbVar.N = i;
    }

    public final void b(boolean z) {
        int i;
        lmb lmbVar = this.d;
        e eVar = lmbVar.f;
        if (lmbVar.b) {
            if (!lmbVar.c) {
                if (z) {
                    nm.Z2(eVar.getParentActivity(), eVar.getClassGuid());
                    return;
                } else {
                    nm.a3(eVar.getParentActivity(), eVar.getClassGuid());
                    return;
                }
            }
            return;
        }
        WindowManager.LayoutParams layoutParams = lmbVar.r;
        if (z) {
            i = 48;
        } else {
            i = 16;
        }
        layoutParams.softInputMode = i;
        try {
            lmbVar.n.updateViewLayout(lmbVar.s, layoutParams);
        } catch (Exception e) {
            ug4.g(e, true);
        }
    }

    public final void c(TLRPC.Document document, Uri uri, long j, d50 d50Var) {
        String uri2;
        String uri3;
        long j2;
        kmb kmbVar;
        lmb lmbVar = this.d;
        ArrayList arrayList = lmbVar.P0;
        if (!lmbVar.K0 && lmbVar.Y >= 0.9f) {
            Uri uri4 = lmbVar.I0;
            if (uri4 == null) {
                uri2 = null;
            } else {
                uri2 = uri4.toString();
            }
            if (uri == null) {
                uri3 = null;
            } else {
                uri3 = uri.toString();
            }
            boolean equals = TextUtils.equals(uri2, uri3);
            boolean z = true;
            if (equals && (kmbVar = lmbVar.D0) != null) {
                if (equals) {
                    lmbVar.J0 = d50Var;
                    d50Var.c = kmbVar;
                    d50Var.b = null;
                    kmbVar.setSpeed(lmb.E1);
                    d50 d50Var2 = lmbVar.J0;
                    d50Var2.a = lmbVar.D0.firstFrameRendered;
                    d50Var2.e = lmbVar.C0;
                    d50Var2.f = lmbVar.F0;
                    d50Var2.d = lmbVar.G0;
                    ug4.b("StoryViewer requestPlayer: same url");
                }
            } else {
                lmbVar.I0 = uri;
                xg6 xg6Var = lmbVar.H0;
                if (xg6Var != null) {
                    xg6Var.e(0L, null);
                }
                wg6 wg6Var = lmbVar.E0;
                if (wg6Var != null) {
                    if (wg6Var.n) {
                        wg6Var.d();
                    } else {
                        wg6Var.h();
                    }
                    lmbVar.E0 = null;
                }
                kmb kmbVar2 = lmbVar.D0;
                if (kmbVar2 != null) {
                    kmbVar2.release(null);
                    lmbVar.D0 = null;
                }
                d50 d50Var3 = lmbVar.J0;
                if (d50Var3 != null) {
                    d50Var3.c = null;
                    d50Var3.b = null;
                    d50Var3.a = false;
                    d50Var3.e = null;
                    d50Var3.f = null;
                    d50Var3.d = null;
                    d50Var3.m();
                    lmbVar.J0 = null;
                }
                if (uri != null) {
                    lmbVar.J0 = d50Var;
                    int i = 0;
                    while (true) {
                        if (i >= arrayList.size()) {
                            break;
                        } else if (((kmb) arrayList.get(i)).uri.equals(uri)) {
                            lmbVar.D0 = (kmb) arrayList.remove(i);
                            break;
                        } else {
                            i++;
                        }
                    }
                    kmb kmbVar3 = lmbVar.D0;
                    if (kmbVar3 == null) {
                        kmbVar3 = new kmb(lmbVar, lmbVar.G0, lmbVar.F0);
                        lmbVar.D0 = kmbVar3;
                        kmbVar3.document = document;
                    }
                    kmbVar3.uri = uri;
                    kmbVar3.setSpeed(lmb.E1);
                    d50 d50Var4 = lmbVar.J0;
                    kmb kmbVar4 = lmbVar.D0;
                    d50Var4.c = kmbVar4;
                    d50Var4.a = false;
                    d50Var4.e = lmbVar.C0;
                    d50Var4.f = lmbVar.F0;
                    d50Var4.d = lmbVar.G0;
                    d50Var4.b = null;
                    TLRPC.Document document2 = kmbVar4.document;
                    if (document2 != null) {
                        ci4.M.put(Long.valueOf(document2.id), 3);
                    } else {
                        ConcurrentHashMap concurrentHashMap = ci4.L;
                    }
                    pg4.I(lmbVar.h).i(3, lmbVar.D0.document, null, null, null, null);
                    if (j == 0) {
                        long j3 = lmbVar.w1;
                        if (j3 != 0) {
                            lmbVar.J0.a = true;
                            j2 = j3;
                            ug4.b("StoryViewer requestPlayer: currentPlayerScope.player start " + uri);
                            ((kmb) lmbVar.J0.c).start(false, lmbVar.A(), uri, j2, lmb.G1, lmb.E1);
                            lmbVar.J0.m();
                        }
                    }
                    j2 = j;
                    ug4.b("StoryViewer requestPlayer: currentPlayerScope.player start " + uri);
                    ((kmb) lmbVar.J0.c).start(false, lmbVar.A(), uri, j2, lmb.G1, lmb.E1);
                    lmbVar.J0.m();
                } else {
                    ug4.b("StoryViewer requestPlayer: url is null (1)");
                }
            }
            if (uri == null) {
                z = false;
            }
            i(false, z);
            lmbVar.w1 = 0L;
            lmbVar.U();
            return;
        }
        xg6 xg6Var2 = lmbVar.H0;
        if (xg6Var2 != null) {
            xg6Var2.e(0L, null);
        }
        wg6 wg6Var2 = lmbVar.E0;
        if (wg6Var2 != null) {
            if (wg6Var2.n) {
                wg6Var2.d();
            } else {
                wg6Var2.h();
            }
            lmbVar.E0 = null;
        }
        ug4.b("StoryViewer requestPlayer ignored, because closed: " + lmbVar.K0 + ", " + lmbVar.Y);
        d50Var.a = false;
        d50Var.c = null;
        d50Var.b = null;
    }

    public final void d(float f) {
        lmb lmbVar = this.d;
        if (lmbVar.v0 != f) {
            lmbVar.v0 = f;
            lmbVar.w.invalidate();
        }
    }

    public final void e() {
        this.d.p1 = false;
    }

    public final void f(boolean z) {
        kmb kmbVar;
        lmb lmbVar = this.d;
        if (!lmbVar.i1 && z && lmbVar.o0) {
            lmbVar.o0 = false;
            d50 d50Var = lmbVar.J0;
            if (d50Var != null && (kmbVar = (kmb) d50Var.c) != null) {
                kmbVar.setSeeking(false);
            }
            tg8 x = lmbVar.x();
            if (x != null) {
                x.invalidate();
            }
        }
        lmbVar.i1 = z;
        lmbVar.U();
    }

    public final void g(boolean z) {
        lmb lmbVar = this.d;
        lmbVar.a1 = z;
        lmbVar.U();
    }

    public final void h(Dialog dialog) {
        this.d.t(dialog);
    }

    public final void i(boolean z, boolean z2) {
        int i;
        int i2;
        lmb lmbVar = this.d;
        xg6 xg6Var = lmbVar.H0;
        int i3 = 8;
        if (xg6Var != null) {
            if (z) {
                i2 = 0;
            } else {
                i2 = 8;
            }
            xg6Var.setVisibility(i2);
        }
        SurfaceView surfaceView = lmbVar.G0;
        if (surfaceView != null) {
            if (z) {
                i = 8;
            } else if (z2) {
                i = 0;
            } else {
                i = 4;
            }
            surfaceView.setVisibility(i);
        }
        dmb dmbVar = lmbVar.F0;
        if (dmbVar != null) {
            if (!z) {
                i3 = 0;
            }
            dmbVar.setVisibility(i3);
        }
    }

    public final void j() {
        int indexOf;
        lmb lmbVar = this.d;
        pfb pfbVar = this.a;
        if (pfbVar != null) {
            if (lmbVar.r0.B0 == null) {
                return;
            }
            ArrayList arrayList = new ArrayList(lmbVar.r0.B0);
            if (lmbVar.r0.getCurrentPeerView() == null) {
                indexOf = -1;
            } else {
                indexOf = arrayList.indexOf(lmbVar.r0.getCurrentPeerView().getCurrentDay());
            }
            if (indexOf >= 0) {
                arrayList.remove(indexOf);
                if (!lmbVar.r0.E(true)) {
                    lmbVar.o(false);
                    return;
                }
                lmbVar.r0.K0 = new bfb(this, pfbVar, arrayList, (byte) 9);
                return;
            }
            lmbVar.o(false);
            return;
        }
        ArrayList arrayList2 = new ArrayList(this.b);
        int indexOf2 = arrayList2.indexOf(Long.valueOf(lmbVar.r0.getCurrentPeerView().getCurrentPeer()));
        if (indexOf2 >= 0) {
            arrayList2.remove(indexOf2);
            if (!lmbVar.r0.E(true)) {
                lmbVar.o(false);
                return;
            }
            lmbVar.r0.K0 = new n19(this, arrayList2, indexOf2, (byte) 24);
            return;
        }
        lmbVar.o(false);
    }
}
