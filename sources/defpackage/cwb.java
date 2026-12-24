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
public final class cwb implements fn8 {
    public final mpb a;
    public final ArrayList b;
    public final Context c;
    public final lwb d;

    public cwb(lwb lwbVar, mpb mpbVar, ArrayList arrayList, Context context) {
        this.d = lwbVar;
        this.a = mpbVar;
        this.b = arrayList;
        this.c = context;
    }

    public final void a(int i, long j) {
        lwb lwbVar = this.d;
        if (lwbVar.N == i && lwbVar.M == j) {
            return;
        }
        lwbVar.M = j;
        lwbVar.N = i;
    }

    public final void b(boolean z) {
        int i;
        lwb lwbVar = this.d;
        e eVar = lwbVar.f;
        if (lwbVar.b) {
            if (!lwbVar.c) {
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
        WindowManager.LayoutParams layoutParams = lwbVar.r;
        if (z) {
            i = 48;
        } else {
            i = 16;
        }
        layoutParams.softInputMode = i;
        try {
            lwbVar.n.updateViewLayout(lwbVar.s, layoutParams);
        } catch (Exception e) {
            tk4.g(e, true);
        }
    }

    public final void c(TLRPC.Document document, Uri uri, long j, u50 u50Var) {
        String uri2;
        String uri3;
        long j2;
        kwb kwbVar;
        lwb lwbVar = this.d;
        ArrayList arrayList = lwbVar.P0;
        if (!lwbVar.K0 && lwbVar.Y >= 0.9f) {
            Uri uri4 = lwbVar.I0;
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
            if (equals && (kwbVar = lwbVar.D0) != null) {
                if (equals) {
                    lwbVar.J0 = u50Var;
                    u50Var.c = kwbVar;
                    u50Var.b = null;
                    kwbVar.setSpeed(lwb.E1);
                    u50 u50Var2 = lwbVar.J0;
                    u50Var2.a = lwbVar.D0.firstFrameRendered;
                    u50Var2.e = lwbVar.C0;
                    u50Var2.f = lwbVar.F0;
                    u50Var2.d = lwbVar.G0;
                    tk4.b("StoryViewer requestPlayer: same url");
                }
            } else {
                lwbVar.I0 = uri;
                gn6 gn6Var = lwbVar.H0;
                if (gn6Var != null) {
                    gn6Var.e(0L, null);
                }
                fn6 fn6Var = lwbVar.E0;
                if (fn6Var != null) {
                    if (fn6Var.n) {
                        fn6Var.d();
                    } else {
                        fn6Var.h();
                    }
                    lwbVar.E0 = null;
                }
                kwb kwbVar2 = lwbVar.D0;
                if (kwbVar2 != null) {
                    kwbVar2.release(null);
                    lwbVar.D0 = null;
                }
                u50 u50Var3 = lwbVar.J0;
                if (u50Var3 != null) {
                    u50Var3.c = null;
                    u50Var3.b = null;
                    u50Var3.a = false;
                    u50Var3.e = null;
                    u50Var3.f = null;
                    u50Var3.d = null;
                    u50Var3.m();
                    lwbVar.J0 = null;
                }
                if (uri != null) {
                    lwbVar.J0 = u50Var;
                    int i = 0;
                    while (true) {
                        if (i >= arrayList.size()) {
                            break;
                        } else if (((kwb) arrayList.get(i)).uri.equals(uri)) {
                            lwbVar.D0 = (kwb) arrayList.remove(i);
                            break;
                        } else {
                            i++;
                        }
                    }
                    kwb kwbVar3 = lwbVar.D0;
                    if (kwbVar3 == null) {
                        kwbVar3 = new kwb(lwbVar, lwbVar.G0, lwbVar.F0);
                        lwbVar.D0 = kwbVar3;
                        kwbVar3.document = document;
                    }
                    kwbVar3.uri = uri;
                    kwbVar3.setSpeed(lwb.E1);
                    u50 u50Var4 = lwbVar.J0;
                    kwb kwbVar4 = lwbVar.D0;
                    u50Var4.c = kwbVar4;
                    u50Var4.a = false;
                    u50Var4.e = lwbVar.C0;
                    u50Var4.f = lwbVar.F0;
                    u50Var4.d = lwbVar.G0;
                    u50Var4.b = null;
                    TLRPC.Document document2 = kwbVar4.document;
                    if (document2 != null) {
                        bm4.M.put(Long.valueOf(document2.id), 3);
                    } else {
                        ConcurrentHashMap concurrentHashMap = bm4.L;
                    }
                    ok4.I(lwbVar.h).i(3, lwbVar.D0.document, null, null, null, null);
                    if (j == 0) {
                        long j3 = lwbVar.w1;
                        if (j3 != 0) {
                            lwbVar.J0.a = true;
                            j2 = j3;
                            tk4.b("StoryViewer requestPlayer: currentPlayerScope.player start " + uri);
                            ((kwb) lwbVar.J0.c).start(false, lwbVar.A(), uri, j2, lwb.G1, lwb.E1);
                            lwbVar.J0.m();
                        }
                    }
                    j2 = j;
                    tk4.b("StoryViewer requestPlayer: currentPlayerScope.player start " + uri);
                    ((kwb) lwbVar.J0.c).start(false, lwbVar.A(), uri, j2, lwb.G1, lwb.E1);
                    lwbVar.J0.m();
                } else {
                    tk4.b("StoryViewer requestPlayer: url is null (1)");
                }
            }
            if (uri == null) {
                z = false;
            }
            i(false, z);
            lwbVar.w1 = 0L;
            lwbVar.U();
            return;
        }
        gn6 gn6Var2 = lwbVar.H0;
        if (gn6Var2 != null) {
            gn6Var2.e(0L, null);
        }
        fn6 fn6Var2 = lwbVar.E0;
        if (fn6Var2 != null) {
            if (fn6Var2.n) {
                fn6Var2.d();
            } else {
                fn6Var2.h();
            }
            lwbVar.E0 = null;
        }
        tk4.b("StoryViewer requestPlayer ignored, because closed: " + lwbVar.K0 + ", " + lwbVar.Y);
        u50Var.a = false;
        u50Var.c = null;
        u50Var.b = null;
    }

    public final void d(float f) {
        lwb lwbVar = this.d;
        if (lwbVar.v0 != f) {
            lwbVar.v0 = f;
            lwbVar.w.invalidate();
        }
    }

    public final void e() {
        this.d.p1 = false;
    }

    public final void f(boolean z) {
        kwb kwbVar;
        lwb lwbVar = this.d;
        if (!lwbVar.i1 && z && lwbVar.o0) {
            lwbVar.o0 = false;
            u50 u50Var = lwbVar.J0;
            if (u50Var != null && (kwbVar = (kwb) u50Var.c) != null) {
                kwbVar.setSeeking(false);
            }
            jn8 w = lwbVar.w();
            if (w != null) {
                w.invalidate();
            }
        }
        lwbVar.i1 = z;
        lwbVar.U();
    }

    public final void g(boolean z) {
        lwb lwbVar = this.d;
        lwbVar.a1 = z;
        lwbVar.U();
    }

    public final void h(Dialog dialog) {
        this.d.t(dialog);
    }

    public final void i(boolean z, boolean z2) {
        int i;
        int i2;
        lwb lwbVar = this.d;
        gn6 gn6Var = lwbVar.H0;
        int i3 = 8;
        if (gn6Var != null) {
            if (z) {
                i2 = 0;
            } else {
                i2 = 8;
            }
            gn6Var.setVisibility(i2);
        }
        SurfaceView surfaceView = lwbVar.G0;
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
        dwb dwbVar = lwbVar.F0;
        if (dwbVar != null) {
            if (!z) {
                i3 = 0;
            }
            dwbVar.setVisibility(i3);
        }
    }

    public final void j() {
        int indexOf;
        lwb lwbVar = this.d;
        mpb mpbVar = this.a;
        if (mpbVar != null) {
            if (lwbVar.r0.B0 == null) {
                return;
            }
            ArrayList arrayList = new ArrayList(lwbVar.r0.B0);
            if (lwbVar.r0.getCurrentPeerView() == null) {
                indexOf = -1;
            } else {
                indexOf = arrayList.indexOf(lwbVar.r0.getCurrentPeerView().getCurrentDay());
            }
            if (indexOf >= 0) {
                arrayList.remove(indexOf);
                if (!lwbVar.r0.E(true)) {
                    lwbVar.o(false);
                    return;
                }
                lwbVar.r0.K0 = new fpb(this, mpbVar, arrayList, (byte) 8);
                return;
            }
            lwbVar.o(false);
            return;
        }
        ArrayList arrayList2 = new ArrayList(this.b);
        int indexOf2 = arrayList2.indexOf(Long.valueOf(lwbVar.r0.getCurrentPeerView().getCurrentPeer()));
        if (indexOf2 >= 0) {
            arrayList2.remove(indexOf2);
            if (!lwbVar.r0.E(true)) {
                lwbVar.o(false);
                return;
            }
            lwbVar.r0.K0 = new s89(this, arrayList2, indexOf2, (byte) 24);
            return;
        }
        lwbVar.o(false);
    }
}
