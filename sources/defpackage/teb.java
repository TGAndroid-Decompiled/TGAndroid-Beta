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
public final class teb implements i88 {
    public final l8b a;
    public final ArrayList b;
    public final Context c;
    public final cfb d;

    public teb(cfb cfbVar, l8b l8bVar, ArrayList arrayList, Context context) {
        this.d = cfbVar;
        this.a = l8bVar;
        this.b = arrayList;
        this.c = context;
    }

    public final void a(int i, long j) {
        cfb cfbVar = this.d;
        if (cfbVar.K == i && cfbVar.J == j) {
            return;
        }
        cfbVar.J = j;
        cfbVar.K = i;
    }

    public final void b(boolean z) {
        int i;
        cfb cfbVar = this.d;
        e eVar = cfbVar.f;
        if (cfbVar.b) {
            if (!cfbVar.c) {
                if (z) {
                    gl.V2(eVar.getParentActivity(), eVar.getClassGuid());
                    return;
                } else {
                    gl.W2(eVar.getParentActivity(), eVar.getClassGuid());
                    return;
                }
            }
            return;
        }
        WindowManager.LayoutParams layoutParams = cfbVar.r;
        if (z) {
            i = 48;
        } else {
            i = 16;
        }
        layoutParams.softInputMode = i;
        try {
            cfbVar.n.updateViewLayout(cfbVar.s, layoutParams);
        } catch (Exception e) {
            yc4.g(e, true);
        }
    }

    public final void c(TLRPC.Document document, Uri uri, long j, c30 c30Var) {
        String uri2;
        String uri3;
        long j2;
        bfb bfbVar;
        cfb cfbVar = this.d;
        ArrayList arrayList = cfbVar.M0;
        if (!cfbVar.H0 && cfbVar.V >= 0.9f) {
            Uri uri4 = cfbVar.F0;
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
            if (equals && (bfbVar = cfbVar.A0) != null) {
                if (equals) {
                    cfbVar.G0 = c30Var;
                    c30Var.c = bfbVar;
                    c30Var.b = null;
                    bfbVar.setSpeed(cfb.B1);
                    c30 c30Var2 = cfbVar.G0;
                    c30Var2.a = cfbVar.A0.firstFrameRendered;
                    c30Var2.e = cfbVar.z0;
                    c30Var2.f = cfbVar.C0;
                    c30Var2.d = cfbVar.D0;
                    yc4.b("StoryViewer requestPlayer: same url");
                }
            } else {
                cfbVar.F0 = uri;
                bb6 bb6Var = cfbVar.E0;
                if (bb6Var != null) {
                    bb6Var.e(0L, null);
                }
                ab6 ab6Var = cfbVar.B0;
                if (ab6Var != null) {
                    if (ab6Var.n) {
                        ab6Var.d();
                    } else {
                        ab6Var.h();
                    }
                    cfbVar.B0 = null;
                }
                bfb bfbVar2 = cfbVar.A0;
                if (bfbVar2 != null) {
                    bfbVar2.release(null);
                    cfbVar.A0 = null;
                }
                c30 c30Var3 = cfbVar.G0;
                if (c30Var3 != null) {
                    c30Var3.c = null;
                    c30Var3.b = null;
                    c30Var3.a = false;
                    c30Var3.e = null;
                    c30Var3.f = null;
                    c30Var3.d = null;
                    c30Var3.m();
                    cfbVar.G0 = null;
                }
                if (uri != null) {
                    cfbVar.G0 = c30Var;
                    int i = 0;
                    while (true) {
                        if (i >= arrayList.size()) {
                            break;
                        } else if (((bfb) arrayList.get(i)).uri.equals(uri)) {
                            cfbVar.A0 = (bfb) arrayList.remove(i);
                            break;
                        } else {
                            i++;
                        }
                    }
                    bfb bfbVar3 = cfbVar.A0;
                    if (bfbVar3 == null) {
                        bfbVar3 = new bfb(cfbVar, cfbVar.D0, cfbVar.C0);
                        cfbVar.A0 = bfbVar3;
                        bfbVar3.document = document;
                    }
                    bfbVar3.uri = uri;
                    bfbVar3.setSpeed(cfb.B1);
                    c30 c30Var4 = cfbVar.G0;
                    bfb bfbVar4 = cfbVar.A0;
                    c30Var4.c = bfbVar4;
                    c30Var4.a = false;
                    c30Var4.e = cfbVar.z0;
                    c30Var4.f = cfbVar.C0;
                    c30Var4.d = cfbVar.D0;
                    c30Var4.b = null;
                    TLRPC.Document document2 = bfbVar4.document;
                    if (document2 != null) {
                        de4.J.put(Long.valueOf(document2.id), 3);
                    } else {
                        ConcurrentHashMap concurrentHashMap = de4.I;
                    }
                    tc4.H(cfbVar.h).i(3, cfbVar.A0.document, null, null, null, null);
                    if (j == 0) {
                        long j3 = cfbVar.t1;
                        if (j3 != 0) {
                            cfbVar.G0.a = true;
                            j2 = j3;
                            yc4.b("StoryViewer requestPlayer: currentPlayerScope.player start " + uri);
                            ((bfb) cfbVar.G0.c).start(false, cfbVar.A(), uri, j2, cfb.D1, cfb.B1);
                            cfbVar.G0.m();
                        }
                    }
                    j2 = j;
                    yc4.b("StoryViewer requestPlayer: currentPlayerScope.player start " + uri);
                    ((bfb) cfbVar.G0.c).start(false, cfbVar.A(), uri, j2, cfb.D1, cfb.B1);
                    cfbVar.G0.m();
                } else {
                    yc4.b("StoryViewer requestPlayer: url is null (1)");
                }
            }
            if (uri == null) {
                z = false;
            }
            i(false, z);
            cfbVar.t1 = 0L;
            cfbVar.U();
            return;
        }
        bb6 bb6Var2 = cfbVar.E0;
        if (bb6Var2 != null) {
            bb6Var2.e(0L, null);
        }
        ab6 ab6Var2 = cfbVar.B0;
        if (ab6Var2 != null) {
            if (ab6Var2.n) {
                ab6Var2.d();
            } else {
                ab6Var2.h();
            }
            cfbVar.B0 = null;
        }
        yc4.b("StoryViewer requestPlayer ignored, because closed: " + cfbVar.H0 + ", " + cfbVar.V);
        c30Var.a = false;
        c30Var.c = null;
        c30Var.b = null;
    }

    public final void d(float f) {
        cfb cfbVar = this.d;
        if (cfbVar.s0 != f) {
            cfbVar.s0 = f;
            cfbVar.w.invalidate();
        }
    }

    public final void e() {
        this.d.m1 = false;
    }

    public final void f(boolean z) {
        bfb bfbVar;
        cfb cfbVar = this.d;
        if (!cfbVar.f1 && z && cfbVar.l0) {
            cfbVar.l0 = false;
            c30 c30Var = cfbVar.G0;
            if (c30Var != null && (bfbVar = (bfb) c30Var.c) != null) {
                bfbVar.setSeeking(false);
            }
            m88 w = cfbVar.w();
            if (w != null) {
                w.invalidate();
            }
        }
        cfbVar.f1 = z;
        cfbVar.U();
    }

    public final void g(boolean z) {
        cfb cfbVar = this.d;
        cfbVar.X0 = z;
        cfbVar.U();
    }

    public final void h(Dialog dialog) {
        this.d.u(dialog);
    }

    public final void i(boolean z, boolean z2) {
        int i;
        int i2;
        cfb cfbVar = this.d;
        bb6 bb6Var = cfbVar.E0;
        int i3 = 8;
        if (bb6Var != null) {
            if (z) {
                i2 = 0;
            } else {
                i2 = 8;
            }
            bb6Var.setVisibility(i2);
        }
        SurfaceView surfaceView = cfbVar.D0;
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
        ueb uebVar = cfbVar.C0;
        if (uebVar != null) {
            if (!z) {
                i3 = 0;
            }
            uebVar.setVisibility(i3);
        }
    }

    public final void j() {
        int indexOf;
        cfb cfbVar = this.d;
        l8b l8bVar = this.a;
        if (l8bVar != null) {
            if (cfbVar.o0.y0 == null) {
                return;
            }
            ArrayList arrayList = new ArrayList(cfbVar.o0.y0);
            if (cfbVar.o0.getCurrentPeerView() == null) {
                indexOf = -1;
            } else {
                indexOf = arrayList.indexOf(cfbVar.o0.getCurrentPeerView().getCurrentDay());
            }
            if (indexOf >= 0) {
                arrayList.remove(indexOf);
                if (!cfbVar.o0.E(true)) {
                    cfbVar.o(false);
                    return;
                }
                cfbVar.o0.H0 = new dva(this, l8bVar, arrayList, (byte) 23);
                return;
            }
            cfbVar.o(false);
            return;
        }
        ArrayList arrayList2 = new ArrayList(this.b);
        int indexOf2 = arrayList2.indexOf(Long.valueOf(cfbVar.o0.getCurrentPeerView().getCurrentPeer()));
        if (indexOf2 >= 0) {
            arrayList2.remove(indexOf2);
            if (!cfbVar.o0.E(true)) {
                cfbVar.o(false);
                return;
            }
            cfbVar.o0.H0 = new i59(this, arrayList2, indexOf2, (byte) 21);
            return;
        }
        cfbVar.o(false);
    }
}
