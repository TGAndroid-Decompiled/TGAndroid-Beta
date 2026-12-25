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
public final class evb implements fm8 {
    public final nob a;
    public final ArrayList b;
    public final Context c;
    public final nvb d;

    public evb(nvb nvbVar, nob nobVar, ArrayList arrayList, Context context) {
        this.d = nvbVar;
        this.a = nobVar;
        this.b = arrayList;
        this.c = context;
    }

    public final void a(int i, long j) {
        nvb nvbVar = this.d;
        if (nvbVar.N == i && nvbVar.M == j) {
            return;
        }
        nvbVar.M = j;
        nvbVar.N = i;
    }

    public final void b(boolean z) {
        int i;
        nvb nvbVar = this.d;
        e eVar = nvbVar.f;
        if (nvbVar.b) {
            if (!nvbVar.c) {
                if (z) {
                    cn.Y2(eVar.getParentActivity(), eVar.getClassGuid());
                    return;
                } else {
                    cn.Z2(eVar.getParentActivity(), eVar.getClassGuid());
                    return;
                }
            }
            return;
        }
        WindowManager.LayoutParams layoutParams = nvbVar.r;
        if (z) {
            i = 48;
        } else {
            i = 16;
        }
        layoutParams.softInputMode = i;
        try {
            nvbVar.n.updateViewLayout(nvbVar.s, layoutParams);
        } catch (Exception e) {
            rk4.g(e, true);
        }
    }

    public final void c(TLRPC.Document document, Uri uri, long j, u50 u50Var) {
        String uri2;
        String uri3;
        long j2;
        mvb mvbVar;
        nvb nvbVar = this.d;
        ArrayList arrayList = nvbVar.P0;
        if (!nvbVar.K0 && nvbVar.Y >= 0.9f) {
            Uri uri4 = nvbVar.I0;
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
            if (equals && (mvbVar = nvbVar.D0) != null) {
                if (equals) {
                    nvbVar.J0 = u50Var;
                    u50Var.c = mvbVar;
                    u50Var.b = null;
                    mvbVar.setSpeed(nvb.E1);
                    u50 u50Var2 = nvbVar.J0;
                    u50Var2.a = nvbVar.D0.firstFrameRendered;
                    u50Var2.e = nvbVar.C0;
                    u50Var2.f = nvbVar.F0;
                    u50Var2.d = nvbVar.G0;
                    rk4.b("StoryViewer requestPlayer: same url");
                }
            } else {
                nvbVar.I0 = uri;
                dn6 dn6Var = nvbVar.H0;
                if (dn6Var != null) {
                    dn6Var.e(0L, null);
                }
                cn6 cn6Var = nvbVar.E0;
                if (cn6Var != null) {
                    if (cn6Var.n) {
                        cn6Var.d();
                    } else {
                        cn6Var.h();
                    }
                    nvbVar.E0 = null;
                }
                mvb mvbVar2 = nvbVar.D0;
                if (mvbVar2 != null) {
                    mvbVar2.release(null);
                    nvbVar.D0 = null;
                }
                u50 u50Var3 = nvbVar.J0;
                if (u50Var3 != null) {
                    u50Var3.c = null;
                    u50Var3.b = null;
                    u50Var3.a = false;
                    u50Var3.e = null;
                    u50Var3.f = null;
                    u50Var3.d = null;
                    u50Var3.m();
                    nvbVar.J0 = null;
                }
                if (uri != null) {
                    nvbVar.J0 = u50Var;
                    int i = 0;
                    while (true) {
                        if (i >= arrayList.size()) {
                            break;
                        } else if (((mvb) arrayList.get(i)).uri.equals(uri)) {
                            nvbVar.D0 = (mvb) arrayList.remove(i);
                            break;
                        } else {
                            i++;
                        }
                    }
                    mvb mvbVar3 = nvbVar.D0;
                    if (mvbVar3 == null) {
                        mvbVar3 = new mvb(nvbVar, nvbVar.G0, nvbVar.F0);
                        nvbVar.D0 = mvbVar3;
                        mvbVar3.document = document;
                    }
                    mvbVar3.uri = uri;
                    mvbVar3.setSpeed(nvb.E1);
                    u50 u50Var4 = nvbVar.J0;
                    mvb mvbVar4 = nvbVar.D0;
                    u50Var4.c = mvbVar4;
                    u50Var4.a = false;
                    u50Var4.e = nvbVar.C0;
                    u50Var4.f = nvbVar.F0;
                    u50Var4.d = nvbVar.G0;
                    u50Var4.b = null;
                    TLRPC.Document document2 = mvbVar4.document;
                    if (document2 != null) {
                        zl4.M.put(Long.valueOf(document2.id), 3);
                    } else {
                        ConcurrentHashMap concurrentHashMap = zl4.L;
                    }
                    mk4.I(nvbVar.h).i(3, nvbVar.D0.document, null, null, null, null);
                    if (j == 0) {
                        long j3 = nvbVar.w1;
                        if (j3 != 0) {
                            nvbVar.J0.a = true;
                            j2 = j3;
                            rk4.b("StoryViewer requestPlayer: currentPlayerScope.player start " + uri);
                            ((mvb) nvbVar.J0.c).start(false, nvbVar.A(), uri, j2, nvb.G1, nvb.E1);
                            nvbVar.J0.m();
                        }
                    }
                    j2 = j;
                    rk4.b("StoryViewer requestPlayer: currentPlayerScope.player start " + uri);
                    ((mvb) nvbVar.J0.c).start(false, nvbVar.A(), uri, j2, nvb.G1, nvb.E1);
                    nvbVar.J0.m();
                } else {
                    rk4.b("StoryViewer requestPlayer: url is null (1)");
                }
            }
            if (uri == null) {
                z = false;
            }
            i(false, z);
            nvbVar.w1 = 0L;
            nvbVar.U();
            return;
        }
        dn6 dn6Var2 = nvbVar.H0;
        if (dn6Var2 != null) {
            dn6Var2.e(0L, null);
        }
        cn6 cn6Var2 = nvbVar.E0;
        if (cn6Var2 != null) {
            if (cn6Var2.n) {
                cn6Var2.d();
            } else {
                cn6Var2.h();
            }
            nvbVar.E0 = null;
        }
        rk4.b("StoryViewer requestPlayer ignored, because closed: " + nvbVar.K0 + ", " + nvbVar.Y);
        u50Var.a = false;
        u50Var.c = null;
        u50Var.b = null;
    }

    public final void d(float f) {
        nvb nvbVar = this.d;
        if (nvbVar.v0 != f) {
            nvbVar.v0 = f;
            nvbVar.w.invalidate();
        }
    }

    public final void e() {
        this.d.p1 = false;
    }

    public final void f(boolean z) {
        mvb mvbVar;
        nvb nvbVar = this.d;
        if (!nvbVar.i1 && z && nvbVar.o0) {
            nvbVar.o0 = false;
            u50 u50Var = nvbVar.J0;
            if (u50Var != null && (mvbVar = (mvb) u50Var.c) != null) {
                mvbVar.setSeeking(false);
            }
            jm8 w = nvbVar.w();
            if (w != null) {
                w.invalidate();
            }
        }
        nvbVar.i1 = z;
        nvbVar.U();
    }

    public final void g(boolean z) {
        nvb nvbVar = this.d;
        nvbVar.a1 = z;
        nvbVar.U();
    }

    public final void h(Dialog dialog) {
        this.d.t(dialog);
    }

    public final void i(boolean z, boolean z2) {
        int i;
        int i2;
        nvb nvbVar = this.d;
        dn6 dn6Var = nvbVar.H0;
        int i3 = 8;
        if (dn6Var != null) {
            if (z) {
                i2 = 0;
            } else {
                i2 = 8;
            }
            dn6Var.setVisibility(i2);
        }
        SurfaceView surfaceView = nvbVar.G0;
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
        fvb fvbVar = nvbVar.F0;
        if (fvbVar != null) {
            if (!z) {
                i3 = 0;
            }
            fvbVar.setVisibility(i3);
        }
    }

    public final void j() {
        int indexOf;
        nvb nvbVar = this.d;
        nob nobVar = this.a;
        if (nobVar != null) {
            if (nvbVar.r0.B0 == null) {
                return;
            }
            ArrayList arrayList = new ArrayList(nvbVar.r0.B0);
            if (nvbVar.r0.getCurrentPeerView() == null) {
                indexOf = -1;
            } else {
                indexOf = arrayList.indexOf(nvbVar.r0.getCurrentPeerView().getCurrentDay());
            }
            if (indexOf >= 0) {
                arrayList.remove(indexOf);
                if (!nvbVar.r0.E(true)) {
                    nvbVar.o(false);
                    return;
                }
                nvbVar.r0.K0 = new gob(this, nobVar, arrayList, (byte) 7);
                return;
            }
            nvbVar.o(false);
            return;
        }
        ArrayList arrayList2 = new ArrayList(this.b);
        int indexOf2 = arrayList2.indexOf(Long.valueOf(nvbVar.r0.getCurrentPeerView().getCurrentPeer()));
        if (indexOf2 >= 0) {
            arrayList2.remove(indexOf2);
            if (!nvbVar.r0.E(true)) {
                nvbVar.o(false);
                return;
            }
            nvbVar.r0.K0 = new v79(this, arrayList2, indexOf2, (byte) 24);
            return;
        }
        nvbVar.o(false);
    }
}
