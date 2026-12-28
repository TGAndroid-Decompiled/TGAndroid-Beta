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
public final class hkb implements xe8 {
    public final wdb a;
    public final ArrayList b;
    public final Context c;
    public final qkb d;

    public hkb(qkb qkbVar, wdb wdbVar, ArrayList arrayList, Context context) {
        this.d = qkbVar;
        this.a = wdbVar;
        this.b = arrayList;
        this.c = context;
    }

    public final void a(int i, long j) {
        qkb qkbVar = this.d;
        if (qkbVar.N == i && qkbVar.M == j) {
            return;
        }
        qkbVar.M = j;
        qkbVar.N = i;
    }

    public final void b(boolean z) {
        int i;
        qkb qkbVar = this.d;
        e eVar = qkbVar.f;
        if (qkbVar.b) {
            if (!qkbVar.c) {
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
        WindowManager.LayoutParams layoutParams = qkbVar.r;
        if (z) {
            i = 48;
        } else {
            i = 16;
        }
        layoutParams.softInputMode = i;
        try {
            qkbVar.n.updateViewLayout(qkbVar.s, layoutParams);
        } catch (Exception e) {
            tg4.g(e, true);
        }
    }

    public final void c(TLRPC.Document document, Uri uri, long j, d50 d50Var) {
        String uri2;
        String uri3;
        long j2;
        pkb pkbVar;
        qkb qkbVar = this.d;
        ArrayList arrayList = qkbVar.P0;
        if (!qkbVar.K0 && qkbVar.Y >= 0.9f) {
            Uri uri4 = qkbVar.I0;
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
            if (equals && (pkbVar = qkbVar.D0) != null) {
                if (equals) {
                    qkbVar.J0 = d50Var;
                    d50Var.c = pkbVar;
                    d50Var.b = null;
                    pkbVar.setSpeed(qkb.E1);
                    d50 d50Var2 = qkbVar.J0;
                    d50Var2.a = qkbVar.D0.firstFrameRendered;
                    d50Var2.e = qkbVar.C0;
                    d50Var2.f = qkbVar.F0;
                    d50Var2.d = qkbVar.G0;
                    tg4.b("StoryViewer requestPlayer: same url");
                }
            } else {
                qkbVar.I0 = uri;
                tg6 tg6Var = qkbVar.H0;
                if (tg6Var != null) {
                    tg6Var.e(0L, null);
                }
                sg6 sg6Var = qkbVar.E0;
                if (sg6Var != null) {
                    if (sg6Var.n) {
                        sg6Var.d();
                    } else {
                        sg6Var.h();
                    }
                    qkbVar.E0 = null;
                }
                pkb pkbVar2 = qkbVar.D0;
                if (pkbVar2 != null) {
                    pkbVar2.release(null);
                    qkbVar.D0 = null;
                }
                d50 d50Var3 = qkbVar.J0;
                if (d50Var3 != null) {
                    d50Var3.c = null;
                    d50Var3.b = null;
                    d50Var3.a = false;
                    d50Var3.e = null;
                    d50Var3.f = null;
                    d50Var3.d = null;
                    d50Var3.m();
                    qkbVar.J0 = null;
                }
                if (uri != null) {
                    qkbVar.J0 = d50Var;
                    int i = 0;
                    while (true) {
                        if (i >= arrayList.size()) {
                            break;
                        } else if (((pkb) arrayList.get(i)).uri.equals(uri)) {
                            qkbVar.D0 = (pkb) arrayList.remove(i);
                            break;
                        } else {
                            i++;
                        }
                    }
                    pkb pkbVar3 = qkbVar.D0;
                    if (pkbVar3 == null) {
                        pkbVar3 = new pkb(qkbVar, qkbVar.G0, qkbVar.F0);
                        qkbVar.D0 = pkbVar3;
                        pkbVar3.document = document;
                    }
                    pkbVar3.uri = uri;
                    pkbVar3.setSpeed(qkb.E1);
                    d50 d50Var4 = qkbVar.J0;
                    pkb pkbVar4 = qkbVar.D0;
                    d50Var4.c = pkbVar4;
                    d50Var4.a = false;
                    d50Var4.e = qkbVar.C0;
                    d50Var4.f = qkbVar.F0;
                    d50Var4.d = qkbVar.G0;
                    d50Var4.b = null;
                    TLRPC.Document document2 = pkbVar4.document;
                    if (document2 != null) {
                        bi4.M.put(Long.valueOf(document2.id), 3);
                    } else {
                        ConcurrentHashMap concurrentHashMap = bi4.L;
                    }
                    og4.I(qkbVar.h).i(3, qkbVar.D0.document, null, null, null, null);
                    if (j == 0) {
                        long j3 = qkbVar.w1;
                        if (j3 != 0) {
                            qkbVar.J0.a = true;
                            j2 = j3;
                            tg4.b("StoryViewer requestPlayer: currentPlayerScope.player start " + uri);
                            ((pkb) qkbVar.J0.c).start(false, qkbVar.A(), uri, j2, qkb.G1, qkb.E1);
                            qkbVar.J0.m();
                        }
                    }
                    j2 = j;
                    tg4.b("StoryViewer requestPlayer: currentPlayerScope.player start " + uri);
                    ((pkb) qkbVar.J0.c).start(false, qkbVar.A(), uri, j2, qkb.G1, qkb.E1);
                    qkbVar.J0.m();
                } else {
                    tg4.b("StoryViewer requestPlayer: url is null (1)");
                }
            }
            if (uri == null) {
                z = false;
            }
            i(false, z);
            qkbVar.w1 = 0L;
            qkbVar.U();
            return;
        }
        tg6 tg6Var2 = qkbVar.H0;
        if (tg6Var2 != null) {
            tg6Var2.e(0L, null);
        }
        sg6 sg6Var2 = qkbVar.E0;
        if (sg6Var2 != null) {
            if (sg6Var2.n) {
                sg6Var2.d();
            } else {
                sg6Var2.h();
            }
            qkbVar.E0 = null;
        }
        tg4.b("StoryViewer requestPlayer ignored, because closed: " + qkbVar.K0 + ", " + qkbVar.Y);
        d50Var.a = false;
        d50Var.c = null;
        d50Var.b = null;
    }

    public final void d(float f) {
        qkb qkbVar = this.d;
        if (qkbVar.v0 != f) {
            qkbVar.v0 = f;
            qkbVar.w.invalidate();
        }
    }

    public final void e() {
        this.d.p1 = false;
    }

    public final void f(boolean z) {
        pkb pkbVar;
        qkb qkbVar = this.d;
        if (!qkbVar.i1 && z && qkbVar.o0) {
            qkbVar.o0 = false;
            d50 d50Var = qkbVar.J0;
            if (d50Var != null && (pkbVar = (pkb) d50Var.c) != null) {
                pkbVar.setSeeking(false);
            }
            bf8 x = qkbVar.x();
            if (x != null) {
                x.invalidate();
            }
        }
        qkbVar.i1 = z;
        qkbVar.U();
    }

    public final void g(boolean z) {
        qkb qkbVar = this.d;
        qkbVar.a1 = z;
        qkbVar.U();
    }

    public final void h(Dialog dialog) {
        this.d.t(dialog);
    }

    public final void i(boolean z, boolean z2) {
        int i;
        int i2;
        qkb qkbVar = this.d;
        tg6 tg6Var = qkbVar.H0;
        int i3 = 8;
        if (tg6Var != null) {
            if (z) {
                i2 = 0;
            } else {
                i2 = 8;
            }
            tg6Var.setVisibility(i2);
        }
        SurfaceView surfaceView = qkbVar.G0;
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
        ikb ikbVar = qkbVar.F0;
        if (ikbVar != null) {
            if (!z) {
                i3 = 0;
            }
            ikbVar.setVisibility(i3);
        }
    }

    public final void j() {
        int indexOf;
        qkb qkbVar = this.d;
        wdb wdbVar = this.a;
        if (wdbVar != null) {
            if (qkbVar.r0.B0 == null) {
                return;
            }
            ArrayList arrayList = new ArrayList(qkbVar.r0.B0);
            if (qkbVar.r0.getCurrentPeerView() == null) {
                indexOf = -1;
            } else {
                indexOf = arrayList.indexOf(qkbVar.r0.getCurrentPeerView().getCurrentDay());
            }
            if (indexOf >= 0) {
                arrayList.remove(indexOf);
                if (!qkbVar.r0.E(true)) {
                    qkbVar.o(false);
                    return;
                }
                qkbVar.r0.K0 = new pdb(this, wdbVar, arrayList, (byte) 7);
                return;
            }
            qkbVar.o(false);
            return;
        }
        ArrayList arrayList2 = new ArrayList(this.b);
        int indexOf2 = arrayList2.indexOf(Long.valueOf(qkbVar.r0.getCurrentPeerView().getCurrentPeer()));
        if (indexOf2 >= 0) {
            arrayList2.remove(indexOf2);
            if (!qkbVar.r0.E(true)) {
                qkbVar.o(false);
                return;
            }
            qkbVar.r0.K0 = new wz8(this, arrayList2, indexOf2, (byte) 26);
            return;
        }
        qkbVar.o(false);
    }
}
